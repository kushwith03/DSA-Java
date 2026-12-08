package Arrays;

import java.util.*;

// LeetCode #1004: Max Consecutive Ones III (Medium)
public class MaxConsecutiveOnesIII {
    public int longestOnes(int[] nums, int k) {
        int len;
        int max=0;
        int count=0;
        int l=0;
        int r=0;
        // for(int i=0;i<nums.length;i++){
        //     count=0;
        //     for(int j=i;j<nums.length;j++){
        //         if(nums[j]==0){
        //             count++;
        //         }
        //         if(count<=k){
        //             len=j-i+1;
        //             max=Math.max(max,len);
        //         }else{
        //             break;
        //         }
        //     }
        // }
        // return max;
        while(r<nums.length){
            if(nums[r]==0){
                count++;
            }
            while(count>k){
                if(nums[l]==0){
                    count--;
                }
                l++;
            }
            max=Math.max(max,r-l+1);
            r++;
        }
        return max;

        
        
    }
}
