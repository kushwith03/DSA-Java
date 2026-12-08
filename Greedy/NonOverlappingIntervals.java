package Greedy;

import java.util.*;

// LeetCode #435: Non-overlapping Intervals (Medium)
public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int removed=0;
        int lastEndTime=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
             if (intervals[i][0] < lastEndTime) {
                removed++; 
            } else{
            
                lastEndTime = intervals[i][1];
            }
            
        }
        return removed;
    }
}
