package Arrays;

import java.util.*;

// LeetCode #2535: Difference Between Element Sum and Digit Sum of an Array (Easy)
public class DifferenceBetweenElementSumAndDigitSumOfAnArray {
    public int differenceOfSum(int[] nums) {
        int s=0;
        int l;
        int d=0;
        for(int i=0;i<nums.length;i++){
            s+=nums[i];
            while(nums[i]>0){
                l=nums[i]%10;
                d+=l;
                nums[i]/=10;
            }
        }
        return Math.abs(s-d);
        
    }
}
