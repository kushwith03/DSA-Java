package Arrays;

import java.util.*;

// LeetCode #1732: Find the Highest Altitude (Easy)
public class FindTheHighestAltitude {
    public int largestAltitude(int[] gain) {
        int[] ans = new int[(gain.length)+1];
        ans[0]=0;
        for(int i=0;i<gain.length;i++){
            ans[i+1]=gain[i]+ans[i];
        }
        int max=ans[0];
        for(int i=1;i<ans.length;i++){
            if(ans[i]>max){
                max=ans[i];
            }
        }
        return max;
        
    }
}
