import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class Lobby {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java Lobby [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            int maxJoltage = 0;
            
            while (s.hasNextLine()) {
                String line = s.nextLine();

                int first = Integer.parseInt(line.substring(0,1));
                int firstPos = 1;

                for (int i = 0; i < line.length() - 1; i++) {
                    int test = Integer.parseInt(line.substring(i,i+1));
                    if (test > first) {
                        first = test;
                        firstPos = i + 1;
                    }
                }

                int second = Integer.parseInt(line.substring(firstPos, firstPos + 1));
                for (int i = firstPos; i < line.length(); i++) {
                    int test = Integer.parseInt(line.substring(i,i+1));
                    if (test > second) {
                        second = test;
                    }
                }

                maxJoltage += (10 * first + second);
            }
            s.close();

            System.out.println("Max joltage is " + maxJoltage);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}