import java.io.File;
import java.io.FileNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MovieTheaterV2 {

    private static long area(long[] pointA, long[] pointB) {
        return ((Math.abs(pointA[0] - pointB[0]) + 1) * (Math.abs(pointA[1] - pointB[1]) + 1));
    }

    private static boolean isPointStrictlyInPolygon(List<long[]> vertices, long y, long x) {
        boolean inside = false;

        int numVertices = vertices.size();
        for (int i = 0; i < numVertices; i++) {
            long[] start = vertices.get(i);
            long[] end = vertices.get((i + 1) % numVertices);

            if (start[1] == end[1] && start[1] > x) {
                long edgeYMin = Math.min(start[0], end[0]);
                long edgeYMax = Math.max(start[0], end[0]);

                if (edgeYMin <= y && y < edgeYMax) {
                    inside = !inside;
                }
            }
        }
        return inside;
    }

    private static boolean isValidRectangle(List<long[]> vertices, long[] pointA, long[] pointB) {
        long rowMin = Math.min(pointA[0], pointB[0]);
        long rowMax = Math.max(pointA[0], pointB[0]);
        long colMin = Math.min(pointA[1], pointB[1]);
        long colMax = Math.max(pointA[1], pointB[1]);

        int numVertices = vertices.size();
        for (int i = 0; i < numVertices; i++) {
            long[] start = vertices.get(i);
            long[] end = vertices.get((i + 1) % numVertices);

            if (start[1] == end[1]) {
                long edgeRowMin = Math.min(start[0], end[0]);
                long edgeRowMax = Math.max(start[0], end[0]);
                if (colMin < start[1] && start[1] < colMax) {
                    if (Math.max(rowMin, edgeRowMin) < Math.min(rowMax, edgeRowMax)) {
                        return false;
                    }
                }
            } else if (start[0] == end[0]) {
                long edgeColMin = Math.min(start[1], end[1]);
                long edgeColMax = Math.max(start[1], end[1]);
                if (rowMin < start[0] && start[0] < rowMax) {
                    if (Math.max(colMin, edgeColMin) < Math.min(colMax, edgeColMax)) {
                        return false;
                    }
                }
            }
        }

        long centerRow = (rowMin + rowMax) / 2;
        long centerCol = (colMin + colMax) / 2;
        return isPointStrictlyInPolygon(vertices, centerRow, centerCol);
    }

    public static void main (String [] args) {
        if (args.length != 1) {
            System.out.println("usage: java MovieTheaterV2 [filename]");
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
                    if (isValidRectangle(points, points.get(i), points.get(j))) {
                        maxArea = Math.max(maxArea, area(points.get(i), points.get(j)));
                    }
                }
            }
            System.out.println("Maximum area is " + maxArea);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return;
        } 
    }

}