import java.io.File;
import java.io.FileNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Scanner;

class Playground {

    public static int NUM_EDGES = 1000;

    private static class Node {
        int x; int y; int z;

        public Node(String s) {
            this.x = Integer.parseInt(s.split(",")[0]);
            this.y = Integer.parseInt(s.split(",")[1]);
            this.z = Integer.parseInt(s.split(",")[2]);
        }

        private double distance(Node other) {
            double dx = this.x - other.x;
            double dy = this.y - other.y;
            double dz = this.z - other.z;
            return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2) + Math.pow(dz, 2));
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Node other = (Node) obj;
            return this.x == other.x && this.y == other.y && this.z == other.z;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y, z);
        }
    }

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java Playground [filename]");
            return;
        }
        
        String filename = args[0];
        Map<Node, Set<Node>> clusterMap = new HashMap<Node, Set<Node>>();

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();

                Node n = new Node(line);
                Set<Node> neighbors = new HashSet<Node>(); neighbors.add(n);

                clusterMap.put(n, neighbors);
            }
            s.close();

            PriorityQueue<Node[]> edges = new PriorityQueue<Node[]>(
                (a, b) -> Double.compare(a[0].distance(a[1]), b[0].distance(b[1]))
            );

            List<Node> nodes = new ArrayList<Node>(clusterMap.keySet());
            for (int i = 0; i < nodes.size(); i++) {
                for (int j = i+1; j < nodes.size(); j++) {
                    edges.add(new Node[] { nodes.get(i), nodes.get(j) } );
                }
            }

            for (int i = 0; i < NUM_EDGES; i++) {
                Node[] edge = edges.poll();
                Set<Node> neighborsZero = clusterMap.get(edge[0]);
                Set<Node> neighborsOne = clusterMap.get(edge[1]);

                if (neighborsZero.contains(edge[1])) {
                    continue;
                }

                neighborsZero.addAll(neighborsOne);
                for (Node neighbor : neighborsZero) {
                    clusterMap.put(neighbor, neighborsZero);
                }
            }

            PriorityQueue<Long> sizes = new PriorityQueue<Long>();
            for (Node n : clusterMap.keySet()) {
                if (!nodes.contains(n)) {
                    continue;
                }

                Set<Node> neighbors = clusterMap.get(n);
                sizes.add(-1 * (long)neighbors.size());

                for (Node o : neighbors) {
                    nodes.remove(o);
                }

                if (nodes.size() == 0) {
                    break;
                }
            }

            long complexSize = -1;
            for (int i = 0; i < 3; i++) {
                long size = sizes.poll();
                complexSize *= (size);
            }

            System.out.println("Size of three largest circuits is " + complexSize);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}