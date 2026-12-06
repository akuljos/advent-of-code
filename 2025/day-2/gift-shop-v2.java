import java.io.File;
import java.io.FileNotFoundException;

import java.util.Scanner;

class GiftShopV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java GiftShopV2 [filename]");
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
                    for (int i = 1; i <= numStr.length() / 2; i++) {
                        if (numStr.length() % i != 0) {
                            continue;
                        }

                        String pattern = numStr.substring(0,i);
                        boolean flag = true;

                        for (int j = i; j <= numStr.length() - i; j += i) {
                            if (!pattern.equals(numStr.substring(j,j + i))) {
                                flag = false;
                                break;
                            }
                        }
                        
                        if (flag) {
                            invalidIDTotal += num;
                            break;
                        }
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