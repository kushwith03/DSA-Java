package Arrays;

import java.util.*;

// LeetCode #2574: Left and Right Sum Differences (Easy)
public class LeftAndRightSumDifferences {
    public int[] leftRightDifference(int[] nums) {
        int[] left=new int[nums.length];
        int[] right=new int[nums.length];
        int[] ans=new int[nums.length];
        left[0]=0;
        right[nums.length-1]=0;
        int index=1;
        for(int i=0;i<nums.length-1;i++){
            left[index]=nums[i]+left[index-1];
            index++;
        }
        index=nums.length-2;
        for(int j=nums.length-1;j>0;j--){
            right[index]=nums[j]+right[index+1];
            index--;
        }
        for(int k=0;k<nums.length;k++){
            ans[k]=Math.abs(left[k]-right[k]);
        }
        return ans;
        
    }
}
