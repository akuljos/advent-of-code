import java.io.File;
import java.io.FileNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MovieTheater {

    private static long area(long[] pointA, long[] pointB) {
        return (Math.abs(pointA[0] - pointB[0] + 1) * Math.abs(pointA[1] - pointB[1] + 1));
    }

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java MovieTheater [filename]");
            return;
        }
        
        String filename = args[0];
        List<long[]> points = new ArrayList<long[]>();

        try {
            File f = new File(filename);
            Scanner s = new Scanner(f);

            while (s.hasNextLine()) {
                String line = s.nextLine();
                String [] lineArr = line.split(",");

                points.add(new long[] { Long.parseLong(lineArr[0]), Long.parseLong(lineArr[1]) });
            }
            s.close();

            long maxArea = 0;
            for (int i = 0; i < points.size(); i++) {
                for (int j = i + 1; j < points.size(); j++) {
                    maxArea = Math.max(maxArea, area(points.get(i), points.get(j)));
                }
            }

            System.out.println("Maximum area is " + maxArea);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}