package com.cv.aoc;

import java.util.LinkedHashSet;
import java.util.Set;

public class Dec3FoggyForest {

    int part1(String map) {
        String[] rows = map.split("\\n");
        Set<Point> trees = new LinkedHashSet<>();
        int r = 0, c;
        for (String row : rows) {
            c = 0;
            for (char col : row.toCharArray()) {
                if (col == '#') {
                    trees.add(new Point(r, c));
                }
                c++;
            }
            r++;
        }
        int totalSquares = 0;
        for (Point p1 : trees) {
            for (Point p2 : trees) {
                int dr = p2.r - p1.r;
                int dc = p2.c - p1.c;

                if (dr == 0 && dc > 0) {
                    Point p3 = new Point(p2.r + dc, p2.c);
                    Point p4 = new Point(p1.r + dc, p1.c);
                    if (trees.contains(p3) && trees.contains(p4)) {
                        totalSquares++;
                    }
                }
            }
        }

        return totalSquares;
    }

    int part2(String map) {
        String[] rows = map.split("\\n");
        Set<Point> trees = new LinkedHashSet<>();
        int r = 0, c;
        for (String row : rows) {
            c = 0;
            for (char col : row.toCharArray()) {
                if (col == '#') {
                    trees.add(new Point(r, c));
                }
                c++;
            }
            r++;
        }
        int totalSquares = 0;
        for (Point p1 : trees) {
            for (Point p2 : trees) {
                int dr = p2.r - p1.r;
                int dc = p2.c - p1.c;

                // - Axis-aligned:  dr == 0, dc > 0 (top edge, left to right)
                // - Rotated:       dr > 0,  dc > 0 (top-right edge, down and right)
                if (dr >= 0 && dc > 0) {
                    Point p3 = new Point(p2.r + dc, p2.c - dr);
                    Point p4 = new Point(p1.r + dc, p1.c - dr);
                    if (trees.contains(p3) && trees.contains(p4)) {
                        totalSquares++;
                    }
                }
            }
        }

        return totalSquares;
    }

    private record Point(int r, int c) {
        @Override
        public String toString() {
            return "[r = " + r + ", c = " + c + "]";
        }
    }
}
