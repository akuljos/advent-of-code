import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class PrintingDepartmentV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java PrintingDepartmentV2 [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            List<int[]> forkliftGrid = new ArrayList<int[]>();
            
            while (s.hasNextLine()) {
                String line = s.nextLine();

                int[] forkliftRow = new int[line.length()+2];
                System.arraycopy(Arrays.stream(line.split("")).mapToInt((String str) -> { if (str.equals("@")) return 1; return 0; }).toArray(), 0, forkliftRow, 1, line.length());

                forkliftGrid.add(forkliftRow);
            }
            s.close();

            forkliftGrid.add(0, new int[forkliftGrid.size() + 2]);
            forkliftGrid.add(new int[forkliftGrid.size() + 1]);

            int accessible = 0;
            boolean removed = true;

            while (removed) {
                removed = false;
                List<int[]> removing = new ArrayList<int[]>();

                for (int row = 1; row < forkliftGrid.size() - 1; row++) {
                    for (int col = 1; col < forkliftGrid.size() - 1; col++) {
                        if (forkliftGrid.get(row)[col] != 1) {
                            continue;
                        }

                        int blockers = 0;
                        for (int i = -1; i <= 1; i++) {
                            for (int j = -1; j <= 1; j++) {
                                blockers += forkliftGrid.get(row + i)[col + j];
                            }
                        }
                        if (blockers <= 4) { accessible++; removed = true; removing.add(new int[] { row, col }); }
                    }
                }

                for (int[] pos : removing) {
                    forkliftGrid.get(pos[0])[pos[1]] = 0;
                }
            }

            System.out.println("Number of toilet paper rolls accessible is " + accessible);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}