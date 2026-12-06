import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class LobbyV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java LobbyV2 [filename]");
            return;
        }
        
        String filename = args[0];

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            long maxJoltage = 0;
            
            while (s.hasNextLine()) {
                String line = s.nextLine();
                long joltage = 0;

                int value = Integer.parseInt(line.substring(0,1));
                int pos = 1;

                for (int iter = 12; iter > 0; iter--) {
                    for (int i = pos; i < line.length() - iter + 1; i++) {
                        int test = Integer.parseInt(line.substring(i,i+1));
                        if (test > value) {
                            value = test;
                            pos = i + 1;
                        }
                    }

                    joltage *= 10; joltage += value;
                    if (iter != 1) {
                        value = Integer.parseInt(line.substring(pos, pos + 1));
                        pos = pos + 1;
                    }
                }

                maxJoltage += joltage;
            }
            s.close();

            System.out.println("Max joltage is " + maxJoltage);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}