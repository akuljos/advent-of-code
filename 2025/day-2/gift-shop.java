import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class GiftShop {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java GiftShop [filename]");
            return;
        }
        
        String filename = args[0];

        long invalidIDTotal = 0;

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);
            
            String[] ranges = s.nextLine().split(",");
            for (String range : ranges) {
                String[] ends = range.split("-");

                long first = Long.parseLong(ends[0]); long last = Long.parseLong(ends[1]);
                for (long num = first; num <= last; num++) {
                    String numStr = Long.toString(num);
                    if (numStr.length() % 2 == 0 && numStr.substring(0, numStr.length() / 2).equals(numStr.substring(numStr.length() / 2))) {
                        invalidIDTotal += num;
                    }
                }
            }

            s.close();

            System.out.println("Total of invalid IDs is " + invalidIDTotal);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}