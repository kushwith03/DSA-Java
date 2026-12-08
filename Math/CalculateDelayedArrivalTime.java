package Math;

import java.util.*;

// LeetCode #2651: Calculate Delayed Arrival Time (Easy)
public class CalculateDelayedArrivalTime {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        return ((arrivalTime+delayedTime)%24);
        
    }
}
