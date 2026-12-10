import java.io.File;
import java.io.FileNotFoundException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

class Cafeteria {

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java Cafeteria [filename]");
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
            comboCafeRanges.add(recentRange);

            long fresh = 0;
            while (s.hasNextLine()) {
                Long id = Long.parseLong(s.nextLine());

                for (long[] range : comboCafeRanges) {
                    if (range[0] <= id && id <= range[1]) {
                        fresh++;
                        continue;
                    }

                    if (id < range[0]) {
                        continue;
                    }
                }
            }
            s.close();

            System.out.println("Number of fresh ingredient IDs is " + fresh);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}