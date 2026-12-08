package Arrays;

import java.util.*;

// LeetCode #2778: Sum of Squares of Special Elements (Easy)
public class SumOfSquaresOfSpecialElements {
    public int sumOfSquares(int[] nums) {
        int ans=0;
        int l=nums.length;
        for(int i=0;i<=nums.length;i++){
            if(l%(i+1)==0 ){
                ans=ans+(int)Math.pow(nums[i],2);
            }
        }
        return ans;
    }
}
