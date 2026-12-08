package Graphs;

import java.util.*;

// LeetCode #210: Course Schedule II (Medium)
public class CourseScheduleII {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n=numCourses;
        int[] order=new int[n];
        int[] degree=new int[n];
        List<Integer>[] adj=new ArrayList[n];
        int idx=0;
        for(int i=0;i<n;i++){
            adj[i]=new ArrayList<>();
        }

        for(int[] curr : prerequisites){
            adj[curr[1]].add(curr[0]);
            degree[curr[0]]++;
        }

        Queue<Integer> queue=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(degree[i]==0){
                queue.add(i);
            }
        }
        int courseCompleted=0;
        while(!queue.isEmpty()){
            int curr=queue.poll();
            order[idx++]=curr;
            for(int next : adj[curr]){
                degree[next]--;
                if(degree[next]==0){
                    queue.add(next);
                }
            }
        }
        if (idx != n) { 
            return new int[0];
        }
        return order;
    }
}
