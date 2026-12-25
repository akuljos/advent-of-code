import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import java.util.Scanner;

class Factory {

    private static class FactoryNode {
        boolean[] lights;
        long flips;

        public FactoryNode(boolean[] lights, long flips) {
            this.lights = lights;
            this.flips = flips;
        }
    }

    private static boolean[] getConfigFromString(String c) {
        boolean[] config = new boolean[c.length() - 2];
        for (int i = 1; i < c.length() - 1; i++) {
            config[i - 1] = c.substring(i,i+1).equals("#");
        }
        return config;
    }

    private static int[] getButtonFromString(String b) {
        String[] buttons = b.substring(1, b.length() - 1).split(",");
        return Arrays.stream(buttons).mapToInt(Integer::parseInt).toArray();
    }

    private static long runBFS(boolean[] goal, List<int[]> buttons) {
        FactoryNode startState = new FactoryNode(new boolean[goal.length], 0);
        Deque<FactoryNode> factoryGraph = new ArrayDeque<FactoryNode>(Arrays.asList(new FactoryNode[] { startState }));
        Set<String> visited = new HashSet<String>();

        while (factoryGraph.size() > 0) {
            FactoryNode currNode = factoryGraph.pop();
            if (Arrays.equals(currNode.lights, goal)) {
                return currNode.flips;
            }

            if (visited.contains(Arrays.toString(currNode.lights))) {
                continue;
            }
            visited.add(Arrays.toString(currNode.lights));

            boolean[] lights = currNode.lights;
            for (int[] button : buttons) {
                boolean[] newLights = lights.clone();
                for (int sw : button) {
                    newLights[sw] = !newLights[sw];
                }
                factoryGraph.add(new FactoryNode(newLights, currNode.flips + 1));
            }
        }

        return -1;
    }

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java Factory [filename]");
            return;
        }
        
        String filename = args[0];
        long totalPresses = 0;

        int count = 1;

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();
                String[] parts = line.split(" ");     

                boolean[] goal = getConfigFromString(parts[0]);
                List<int[]> buttons = new ArrayList<int[]>();
                for (int i = 1; i < parts.length - 1; i++) {
                    buttons.add(getButtonFromString(parts[i]));
                }

                totalPresses += runBFS(goal, buttons);
                count++;
            }
            s.close();

            System.out.println("Minimum button presses is " + totalPresses);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}