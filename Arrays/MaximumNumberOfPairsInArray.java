package Arrays;

import java.util.*;

// LeetCode #2341: Maximum Number of Pairs in Array (Easy)
public class MaximumNumberOfPairsInArray {
    public int[] numberOfPairs(int[] nums){
        int[] ans=new int[2];
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j] && nums[i]!=-1){
                    count++;
                    nums[i]=-1;
                    nums[j]=-1;
                }
            }
        }
        ans[0]=count;
        ans[1]=nums.length-count*2;
        return ans;
        
    }
}
