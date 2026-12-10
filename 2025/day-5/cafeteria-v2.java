import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

class CafeteriaV2 {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java CafeteriaV2 [filename]");
            return;
        }
        
        String filename = args[0];
        PriorityQueue<long[]> cafeRanges = new PriorityQueue<>((long[] n1, long[] n2) -> Long.compare(n1[0], n2[0]));
        List<long[]> comboCafeRanges = new ArrayList<long[]>();

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);
            
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line == "") {
                    break;
                }

                cafeRanges.add(Arrays.stream(line.split("-")).mapToLong(i -> Long.parseLong(i)).toArray());
            }

            long[] recentRange = cafeRanges.poll();
            while (cafeRanges.size() > 0) {
                long[] currRange = cafeRanges.poll();

                if (recentRange[1] < currRange[0]) {
                    comboCafeRanges.add(recentRange);
                    recentRange = currRange;
                } else {
                    recentRange[1] = Math.max(recentRange[1], currRange[1]);
                }
            }
            s.close();
            comboCafeRanges.add(recentRange);

            long totalFresh = 0;
            for (long[] range : comboCafeRanges) {
                totalFresh += (range[1] - range[0] + 1);
            }
            

            System.out.println("Number of fresh ingredient IDs is " + totalFresh);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}