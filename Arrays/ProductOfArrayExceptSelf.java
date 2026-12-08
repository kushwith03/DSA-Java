package Arrays;

import java.util.*;

// LeetCode #238: Product of Array Except Self (Medium)
public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int count=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count++;
                k=i;
            }else{
                prod*=nums[i];
            }
        }if(count==1){
            for(int i=0;i<nums.length;i++){
                nums[i]=0;
            }
            nums[k]=prod;
        }else if(count>1){
            for(int i=0;i<nums.length;i++){
                nums[i]=0;
            }
        }else{
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0){
                    nums[i]=prod/1;
                }else{
                    nums[i]=prod/nums[i];
                }
            }
        }
        return nums;
        
    }
}
