package Arrays;

import java.util.*;

// LeetCode #3289: The Two Sneaky Numbers of Digitville (Easy)
public class TheTwoSneakyNumbersOfDigitville {
    public int[] getSneakyNumbers(int[] nums) {
        int[] ans=new int[2];
        int max=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] temp=new int[max+1];
        for(int i=0;i<nums.length;i++){
            temp[nums[i]]++;
        }

        for(int i=0;i<temp.length;i++){
            if(temp[i]>1){
                ans[k++]=i;
            }
        }
        return ans;
        
    }
}
