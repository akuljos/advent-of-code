import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class SecretEntrance {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java SecretEntrance [filename]");
            return;
        }
        
        String filename = args[0];
        int dialVal = 50;

        int zeroCount = 0;

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();

                String direction = line.substring(0,1);
                int number = Integer.parseInt(line.substring(1));

                if (direction.equals("L")) {
                    dialVal -= number;
                } else {
                    dialVal += number;
                }
                dialVal += 100; dialVal %= 100;

                if (dialVal == 0) {
                    zeroCount++;
                }
            }

            s.close();

            System.out.println("Count of zero hits is " + zeroCount);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}