package Arrays;

import java.util.*;

// LeetCode #1470: Shuffle the Array (Easy)
public class ShuffleTheArray {
    public int[] shuffle(int[] nums, int n) {
        int[] ans=new int[n*2];
        int index=0;
        int oddindex=1;
        for(int i=0;i<n;i++){
            ans[index]=nums[i];
            index=index+2;
        }
        for(int j=n;j<n*2;j++){
            ans[oddindex]=nums[j];
            oddindex+=2;
        }
        return ans;
        
    }
}
