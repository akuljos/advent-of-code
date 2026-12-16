import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Laboratories {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java Laboratories [filename]");
            return;
        }
        
        String filename = args[0];
        List<List<Integer>> mirrors = new ArrayList<List<Integer>>();
        List<List<Integer>> visited = new ArrayList<List<Integer>>();
        List<int[]> beams = new ArrayList<int[]>();

        int row = 0;

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();

                List<Integer> mirrorRow = new ArrayList<Integer>();
                List<Integer> visitedRow = new ArrayList<Integer>();
                for (int col = 0; col < line.length(); col++) {
                    if (line.substring(col,col+1).equals("^")) {
                        mirrorRow.add(1);
                    } else {
                        mirrorRow.add(0);
                    }
                    visitedRow.add(0);
                    
                    if (line.substring(col,col+1).equals("S")) {
                        beams.add(new int[] { row, col });
                    }
                }
                mirrors.add(mirrorRow);
                visited.add(visitedRow);
                row++;
            }
            s.close();

            int numRows = row; int numCols = mirrors.get(0).size();

            int splits = 0;
            while (beams.size() > 0) {
                int[] beam = beams.remove(0);
                
                if (beam[0] >= numRows || beam[1] < 0 || beam[1] >= numCols || visited.get(beam[0]).get(beam[1]) == 1) {
                    continue;
                }
                visited.get(beam[0]).set(beam[1], 1);

                if (mirrors.get(beam[0]).get(beam[1]) == 1) {
                    splits++;
                    beams.add(new int[] { beam[0], beam[1] - 1 });
                    beams.add(new int[] { beam[0], beam[1] + 1 });
                } else {
                    beams.add(new int[] { beam[0] + 1, beam[1] });
                }
            }

            System.out.println("Number of splits is " + splits);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}