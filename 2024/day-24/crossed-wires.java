import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class CrossedWires {

    private static void determineWireValues(String wire) {
        List<String> wireCompute = wireTree.get(wire);

        if (!wireValues.containsKey(wireCompute.get(1))) {
            determineWireValues(wireCompute.get(1));
        }
        int wireValueOne = wireValues.get(wireCompute.get(1));

        if (!wireValues.containsKey(wireCompute.get(2))) {
            determineWireValues(wireCompute.get(2));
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

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java CrossedWires [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line == "") break;

                String[] wireParts = line.split(": ");
                wireValues.put(wireParts[0], Integer.parseInt(wireParts[1]));
            }

            while (s.hasNextLine()) {
                String line = s.nextLine();

                String[] wireParts = line.split(" ");
                wireTree.put(wireParts[4], Arrays.asList(new String[] { wireParts[1], wireParts[0], wireParts[2] }));
            }

            s.close(); 
            
            long arithmeticValue = 0L;
            for (String wire : wireTree.keySet()) {
                if (wire.substring(0,1).equals("z")) {
                    determineWireValues(wire);

                    int pos = Integer.parseInt(wire.substring(1));
                    arithmeticValue |= ((long)(wireValues.get(wire)) << pos);
                }
            }

            System.out.println("Arithmetic value of wires is " + arithmeticValue);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

    private static Map<String, Integer> wireValues = new HashMap<String, Integer>();
    private static Map<String, List<String>> wireTree = new HashMap<String, List<String>>();

}