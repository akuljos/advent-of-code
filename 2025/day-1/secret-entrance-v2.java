import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class SecretEntranceV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java SecretEntranceV2 [filename]");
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

                boolean pos = dialVal > 0;
                boolean notZero = dialVal != 0;

                if (direction.equals("L")) {
                    dialVal -= number;
                } else {
                    dialVal += number;
                }

                if (dialVal == 0) {
                    zeroCount++;
                    continue;
                }

                zeroCount += Math.abs(dialVal) / 100;
                if (notZero && (pos && dialVal < 0 || !pos && dialVal > 0)) {
                    zeroCount++;
                }
                dialVal %= 100; dialVal += 100; dialVal %= 100;
            }

            s.close();

            System.out.println("Count of zero hits is " + zeroCount);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}