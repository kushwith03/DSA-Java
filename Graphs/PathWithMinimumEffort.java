package Graphs;

import java.util.*;

// LeetCode #1631: Path With Minimum Effort (Medium)
public class PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        int R = heights.length;
        int C = heights[0].length;
        int[][] effort = new int[R][C];
        for (int i = 0; i < R; i++) {
            Arrays.fill(effort[i], Integer.MAX_VALUE);
        }
        effort[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, 0, 0});
        int[][] DIRS = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currEffort = curr[0];
            int r = curr[1];
            int c = curr[2];
            if (r == R - 1 && c == C - 1) {
                return currEffort;
            }
            if (currEffort > effort[r][c]) {
                continue;
            }
            for (int[] d : DIRS) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nr < R && nc >= 0 && nc < C) {
                    int step = Math.abs(heights[r][c] - heights[nr][nc]);
                    int newEffort = Math.max(currEffort, step);
                  
                    if (newEffort < effort[nr][nc]) {
                        effort[nr][nc] = newEffort;
                        pq.offer(new int[]{newEffort, nr, nc});
                    }
                }
            }
        }
        return 0;
    }
}
