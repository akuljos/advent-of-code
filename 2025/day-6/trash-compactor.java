import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class TrashCompactor {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java TrashCompactor [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            String [] operators = new String[1];
            List<long[]> arithmeticLines = new ArrayList<long[]>();

            while (s.hasNextLine()) {
                String line = s.nextLine();

                if (s.hasNextLine()) {
                    arithmeticLines.add(Arrays.stream(line.split(" ")).filter(i -> !i.equals("")).mapToLong(i -> Long.parseLong(i)).toArray());
                } else {
                    operators = Arrays.stream(line.split(" ")).filter(i -> i != "").toArray(String[]::new);
                }
            }
            s.close();

            long total = 0L;
            for (int i = 0; i < operators.length; i++) {
                long currTotal = 0;
                if (operators[i].equals("*")) {
                    currTotal = 1;
                    for (int j = 0; j < arithmeticLines.size(); j++) {
                        currTotal *= (arithmeticLines.get(j)[i]);
                    }
                } else {
                    for (int j = 0; j < arithmeticLines.size(); j++) {
                        currTotal += (arithmeticLines.get(j)[i]);
                    }
                }
                total += currTotal;
            }

            System.out.println("Homework total answer is " + total);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}