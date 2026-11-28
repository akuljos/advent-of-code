import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.util.stream.Collectors;

class CodeChronicle {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java CodeChronicle [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            List<String[]> current = new ArrayList<String[]>();
            List<int[]> locks = new ArrayList<int[]>();
            List<int[]> keys = new ArrayList<int[]>();

            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.equals("")) {
                    int[] item = new int[5];
                    if (current.get(0)[0].equals("#")) {
                        for (int col = 0; col < 5; col++) {
                            int count = 0; int row = 1;
                            String bit = current.get(row)[col];

                            while (row < 6 && !bit.equals(".")) {
                                count++; row++;
                                bit = current.get(row)[col];
                            }
                            item[col] = count;
                        }
                        locks.add(item);
                    } else {
                        for (int col = 0; col < 5; col++) {
                            int count = 0; int row = 5;
                            String bit = current.get(row)[col];

                            while (row > 0 && !bit.equals(".")) {
                                count++; row--;
                                bit = current.get(row)[col];
                            }
                            item[col] = count;
                        }
                        keys.add(item);
                    }
                    current = new ArrayList<String[]>();
                    continue;
                }

                current.add(line.split(""));
            }
            int[] item = new int[5];
            if (current.get(0)[0].equals("#")) {
                for (int col = 0; col < 5; col++) {
                    int count = 0; int row = 1;
                    String bit = current.get(row)[col];

                    while (row < 6 && !bit.equals(".")) {
                        count++; row++;
                        bit = current.get(row)[col];
                    }
                    item[col] = count;
                }
                locks.add(item);
            } else {
                for (int col = 0; col < 5; col++) {
                    int count = 0; int row = 5;
                    String bit = current.get(row)[col];

                    while (row > 0 && !bit.equals(".")) {
                        count++; row--;
                        bit = current.get(row)[col];
                    }
                    item[col] = count;
                }
                keys.add(item);
            }

            s.close();

            int combos = 0;
            for (int[] lock : locks) {
                for (int [] key : keys) {
                    boolean flag = true;
                    for (int i = 0; i < 5; i++) {
                        if (lock[i] + key[i] > 5) {
                            flag = false;
                            break;
                        }
                    }
                    if (flag) {
                        combos++;
                    }
                }
            }

            System.out.println("Number of lock/key combos is " + combos);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}