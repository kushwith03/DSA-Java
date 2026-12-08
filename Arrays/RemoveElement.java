package Arrays;

import java.util.*;

// LeetCode #27: Remove Element (Easy)
public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k++]=nums[i];
            }
        }
        return k;

        
    }
}
