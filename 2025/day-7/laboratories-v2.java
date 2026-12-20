import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class LaboratoriesV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java LaboratoriesV2 [filename]");
            return;
        }
        
        String filename = args[0];
        List<List<Integer>> mirrors = new ArrayList<List<Integer>>();
        List<List<Long>> numPaths = new ArrayList<List<Long>>();
        int startRow = 0; int startCol = 0;

        int currRow = 0;

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();

                List<Integer> mirrorRow = new ArrayList<Integer>();
                List<Long> numPathsRow = new ArrayList<Long>();
                for (int col = 0; col < line.length(); col++) {
                    if (line.substring(col,col+1).equals("^")) {
                        mirrorRow.add(1);
                    } else {
                        mirrorRow.add(0);
                    }
                    numPathsRow.add(0L);

                    if (line.substring(col,col+1).equals("S")) {
                        startRow = currRow;
                        startCol = col;
                    }
                }
                mirrors.add(mirrorRow);
                numPaths.add(numPathsRow);
                currRow++;
            }
            s.close();

            int numRows = currRow; int numCols = mirrors.get(0).size();

            for (int col = 0; col < numCols; col++) {
                numPaths.get(numRows - 1).set(col, 1L);
            } 

            for (int row = numRows - 2; row >= 0; row--) {
                for (int col = 0; col < numCols; col++) {
                    if (mirrors.get(row).get(col) == 1) {
                        numPaths.get(row).set(col, numPaths.get(row + 1).get(col - 1) + numPaths.get(row + 1).get(col + 1));
                    } else {
                        numPaths.get(row).set(col, numPaths.get(row + 1).get(col));
                    }
                }
            }
            
            System.out.println("Number of paths is " + numPaths.get(startRow).get(startCol));

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}