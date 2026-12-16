import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class TrashCompactorV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java TrashCompactorV2 [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            String operators = "";
            List<String> arithmeticLines = new ArrayList<String>();

            while (s.hasNextLine()) {
                String line = s.nextLine();

                if (s.hasNextLine()) {
                    arithmeticLines.add(line);
                } else {
                    operators = line;
                }
            }

            int maxLength = operators.length();
            for (String line : arithmeticLines) {
                maxLength = Math.max(maxLength, line.length());
            }
            
            operators += (String.valueOf(' ').repeat(maxLength - operators.length()));
            for (String line : arithmeticLines) {
                line += (String.valueOf(' ').repeat(maxLength - line.length()));
            }

            long total = 0L;
            List<Long> numbers = new ArrayList<Long>();
            for (int i = maxLength - 1; i >= 0; i--) {
                String number = "";
                for (String line : arithmeticLines) {
                    number += line.substring(i,i+1);
                }
                numbers.add(Long.parseLong(number.strip()));

                String operator = operators.substring(i,i+1);
                if (operator.equals("*")) {
                    long currTotal = 1L;
                    for (Long num : numbers) {
                        currTotal *= num;
                    }
                    total += currTotal;

                    numbers = new ArrayList<Long>();
                    i--;
                }
                if (operator.equals("+")) {
                    for (Long num : numbers) {
                        total += num;
                    }
                    
                    numbers = new ArrayList<Long>();
                    i--;
                }                
            }

            System.out.println("Homework total answer is " + total);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}