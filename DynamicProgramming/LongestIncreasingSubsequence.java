package DynamicProgramming;

import java.util.*;

// LeetCode #300: Longest Increasing Subsequence (Medium)
public class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        int[] tails=new int[nums.length];
        int tailsFilled=0;
        for(int i=0;i<nums.length;i++){
            // int j=0;
            // for(j=0;j<tailsFilled;j++){
            //     if(tails[j]>=nums[i]){
            //         break;
            //     }
            // }
            int pos=bs(tails,0,tailsFilled,nums[i]);
            tails[pos]=nums[i];
            if(tailsFilled==pos){
                tailsFilled++;
            }
        }
        return tailsFilled;
    }
    public int bs(int[] tails,int low,int high,int k){
        
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(tails[mid]>=k){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}
