package BitManipulation;

import java.util.*;

// LeetCode #287: Find the Duplicate Number (Medium)
public class FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] temp=new int[max+1];
        for(int i=0;i<nums.length;i++){
            temp[nums[i]]++;
        }
        for(int i=0;i<temp.length;i++){
            if(temp[i]>1){
                return i;
            }
        }
        return -1;
        
    }
}
