package Arrays;

import java.util.*;

// LeetCode #442: Find All Duplicates in an Array (Medium)
public class FindAllDuplicatesInAnArray {
    public List<Integer> findDuplicates(int[] nums) {
        int max=0;
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] temp=new int[max+1];
        for(int i=0;i<nums.length;i++){
            temp[nums[i]]++;
        }
        for(int i=0;i<temp.length;i++){
            if(temp[i]>1){
                ans.add(i);
            }
        }
        return ans;
        
    }
}
