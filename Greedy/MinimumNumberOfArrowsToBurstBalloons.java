package Greedy;

import java.util.*;

// LeetCode #452: Minimum Number of Arrows to Burst Balloons (Medium)
public class MinimumNumberOfArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)->(Integer.compare(a[1], b[1])));
        int arrows=1;
        int lastBurst=points[0][1];
        for(int i=1;i<points.length;i++){
            if(points[i][0]>lastBurst){
                arrows++;
                lastBurst = points[i][1];
            }
        }
        return arrows;

    }
}
