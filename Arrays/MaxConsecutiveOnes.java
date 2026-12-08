package Arrays;

import java.util.*;

// LeetCode #485: Max Consecutive Ones (Easy)
public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        // int count=0;
        // int max=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==1){
        //         count++;
        //         max=Math.max(max,count);
        //     }else{
        //         count=0;
        //     }
        // }
        // return max; 
        int l=0;
        int r=0;
        int cur=0;
        int max=0;
        while(r<nums.length){
            if(nums[r]==1){
                cur=r-l+1;
                max=Math.max(cur,max);
                r++;
            }else{
                l=r+1;
                r++;
            }
        }  
        return max;
    }
}
