package Arrays;

import java.util.*;

// LeetCode #1365: How Many Numbers Are Smaller Than the Current Number (Easy)
public class HowManyNumbersAreSmallerThanTheCurrentNumber {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[]ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]>nums[j] && i!=j){
                    count++;
                }

            }
            ans[i]=count;     
        }
        return ans;
    }
}
