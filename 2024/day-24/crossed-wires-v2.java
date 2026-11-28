import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class CrossedWiresV2 {
    private static void determineWireValues(String wire, Map<String, Integer> wireValues) {
        List<String> wireCompute = wireTree.get(wire);

        if (!wireValues.containsKey(wireCompute.get(1))) {
            determineWireValues(wireCompute.get(1), wireValues);
        }
        int wireValueOne = wireValues.get(wireCompute.get(1));

        if (!wireValues.containsKey(wireCompute.get(2))) {
            determineWireValues(wireCompute.get(2), wireValues);
        }
        int wireValueTwo = wireValues.get(wireCompute.get(2));

        if (wireCompute.get(0).equals("AND")) {
            wireValues.put(wire, wireValueOne & wireValueTwo); 
        }
        if (wireCompute.get(0).equals("OR")) {
            wireValues.put(wire, wireValueOne | wireValueTwo);
        }
        if (wireCompute.get(0).equals("XOR")) {
            wireValues.put(wire, wireValueOne ^ wireValueTwo);
        }
    }

    private static boolean validate(int testWire) {
        for (int x = 0; x < 2; x++) {
            for (int y = 0; y < 2; y++) {
                for (int c = 0; c < 2; c++) {
                    Map<String, Integer> wireValues = new HashMap<String, Integer>();
                    for (int wire = 0; wire < 45; wire++) {
                        wireValues.put(String.format("x%02d", wire), 0);
                        wireValues.put(String.format("y%02d", wire), 0);
                    }
                    wireValues.put(String.format("x%02d", testWire), x);
                    wireValues.put(String.format("y%02d", testWire), y);
                    if (testWire > 0) {
                        wireValues.put(String.format("x%02d", testWire-1), c);
                        wireValues.put(String.format("y%02d", testWire-1), c);
                    } else if (c == 1) {
                        continue;
                    }
                    determineWireValues(String.format("z%02d", testWire), wireValues);
                    if (wireValues.get(String.format("z%02d", testWire)) != ((x + y + c) % 2)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static Set<String> determineWireSet(String wire) {
        Set<String> wireSet = new HashSet<String>(Arrays.asList(new String[] { wire }));
        List<String> wireConn = wireTree.get(wire);
        if (wireTree.containsKey(wireConn.get(1))) {
            wireSet.addAll(determineWireSet(wireConn.get(1)));
        }
        if (wireTree.containsKey(wireConn.get(2))) {
            wireSet.addAll(determineWireSet(wireConn.get(2)));
        }
        return wireSet;
    }

    // function for testing
    private static void printImpactConnections(int wire) {
        Set<String> higherWire = determineWireSet(String.format("z%02d", wire));
        Set<String> lowerWire = determineWireSet(String.format("z%02d", wire - 1));
        higherWire.removeAll(lowerWire);

        for (String currWire : higherWire) {
            List<String> currWireEq = wireTree.get(currWire);
            System.out.println(String.format("%s = %s %s %s", currWire, currWireEq.get(1), currWireEq.get(0), currWireEq.get(2)));
        }
    }

    private static String findWire(String operation, String opOne, String opTwo) {
        for (String wire : wireTree.keySet()) {
            List<String> wireConn = wireTree.get(wire);
            if (!operation.equals("") && !operation.equals(wireConn.get(0))) {
                continue;
            }
            if (!opOne.equals("") && !opOne.equals(wireConn.get(1)) && !opOne.equals(wireConn.get(2))) {
                continue;
            }
            if (!opTwo.equals("") && !opTwo.equals(wireConn.get(2)) && !opTwo.equals(wireConn.get(1))) {
                continue;
            }
            return wire;
        }
        return "";
    }

    private static void swap(List<String> toSwap) {
        List<String> tmp = new ArrayList<String>(wireTree.get(toSwap.get(0)));
        wireTree.put(toSwap.get(0), new ArrayList<String>(wireTree.get(toSwap.get(1))));
        wireTree.put(toSwap.get(1), tmp);
    }

    private static List<String> fixBit(int wire) {
        /*
            zn = nxor XOR m1
            nxor = xn XOR yn
            m1 = m2 OR prevand
            prevand = xn-1 AND yn-1 
            m2 = prevxor AND (smth from prev)
            prevxor = xn-1 XOR yn-1
        */

        System.out.println("Issue with wire " + wire);
        String prevxor = findWire("XOR", String.format("x%02d", wire-1), String.format("y%02d", wire-1));
        String prevand = findWire("AND", String.format("x%02d", wire-1), String.format("y%02d", wire-1));
        String nxor = findWire("XOR", String.format("x%02d", wire), String.format("y%02d", wire));
        String m2 = findWire("AND", prevxor, "");
        String m1 = findWire("OR", m2, prevand);
        String zn = findWire("XOR", nxor, m1);
        List<String> toSwap = new ArrayList<String>();
        if (zn.equals("")) {
            zn = String.format("z%02d", wire);
            Set<String> wireInputs = new HashSet<String>(Arrays.asList(new String[] { wireTree.get(zn).get(1), wireTree.get(zn).get(2) }));
            Set<String> computedInputs = new HashSet<String>(Arrays.asList(new String[] { nxor, m1 }));

            Set<String> leftDiff = new HashSet<String>(wireInputs);
            leftDiff.removeAll(computedInputs);

            Set<String> rightDiff = new HashSet<String>(computedInputs);
            rightDiff.removeAll(wireInputs);

            leftDiff.addAll(rightDiff);
            toSwap = new ArrayList<String>(leftDiff);
        }
        if (!zn.equals(String.format("z%02d", wire))) {
            toSwap = Arrays.asList(new String[] { String.format("z%02d", wire), zn });
        }
        swap(toSwap);

        return toSwap;
    }

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java CrossedWiresV2 [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.equals("")) break;
            }

            while (s.hasNextLine()) {
                String line = s.nextLine();

                String[] wireParts = line.split(" ");
                wireTree.put(wireParts[4], Arrays.asList(new String[] { wireParts[1], wireParts[0], wireParts[2] }));
            }

            s.close(); 


            Set<String> swappedWires = new HashSet<String>();
            for (int wire = 0; wire < 45; wire++) {
                if (validate(wire)) {
                    continue;
                }
                swappedWires.addAll(fixBit(wire));
            }
            
            List<String> swappedWiresSorted = new ArrayList<String>(swappedWires);
            swappedWiresSorted.sort(Comparator.naturalOrder());

            System.out.println("List of swapped wires is " + String.join(",", swappedWiresSorted));

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

    
    private static Map<String, List<String>> wireTree = new HashMap<String, List<String>>();

}