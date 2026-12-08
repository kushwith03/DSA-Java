package Greedy;

import java.util.*;

// LeetCode #3074: Apple Redistribution into Boxes (Easy)
public class AppleRedistributionIntoBoxes {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int ans=0;
        for(int i=0;i<apple.length;i++){
            ans+=apple[i];
        }
        Arrays.sort(capacity);
        for(int i=capacity.length-1;i>=0;i--){
            ans-=capacity[i];
            if(ans<=0){
                return capacity.length-i;
            }
        }  
        return 0;
    }
}
