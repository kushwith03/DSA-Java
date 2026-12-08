package Graphs;

import java.util.*;

// LeetCode #207: Course Schedule (Medium)
public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<Integer>[] adj = new ArrayList[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] p : prerequisites) {
            int course = p[0];
            int prereq = p[1];
            adj[prereq].add(course);
            inDegree[course]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        int completedCount = 0;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            completedCount++;
           
            for (int next : adj[curr]) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return completedCount == numCourses;

    }
}
