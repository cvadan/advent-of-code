package com.cv.aoc;

public class Dec2FulminatingFarmland {
    int part1(String program) {
        int totalDistance = 0;
        char start = 'r';
        for (char c : program.toCharArray()) {
            totalDistance += distanceBetweenWaypoints(start, c);
            start = c;
        }
        return totalDistance;
    }

    int part2(String initialProgram) {
        String allWaypoints = "roygbv";
        int[] frequencies = new int[26];
        for (char waypoint : initialProgram.toCharArray()) {
            frequencies[waypoint - 'a']++;
        }

        char currentWaypoint = 'r';
        int totalDistance = 0;
        for (int i = 0; i < initialProgram.length(); i++) {
            int farthestWaypointDistance = 0;
            char farthestWaypoint = currentWaypoint;
            for (char waypoint : allWaypoints.toCharArray()) {
                if (frequencies[waypoint - 'a'] > 0) {
                    int distance = distanceBetweenWaypoints(currentWaypoint, waypoint);
                    if (distance > farthestWaypointDistance) {
                        farthestWaypointDistance = distance;
                        farthestWaypoint = waypoint;
                    }
                }
            }
            totalDistance += farthestWaypointDistance;
            frequencies[farthestWaypoint - 'a']--;
            currentWaypoint = farthestWaypoint;
        }
        return totalDistance;
    }

    private int distanceBetweenWaypoints(char start, char dest) {
        String waypoints = "roygbvroygbv";
        int indexOfStart = waypoints.indexOf(start);
        int indexOfDest = waypoints.indexOf(dest, indexOfStart + 1);
        return indexOfDest - indexOfStart;
    }
}
