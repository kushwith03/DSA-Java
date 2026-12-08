package Arrays;

import java.util.*;

// LeetCode #3731: Find Missing Elements (Easy)
public class FindMissingElements {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int min=nums[0];
        int max=nums[0];
        for(int num:nums){
            min=Math.min(min,num);
            max=Math.max(max,num);
        }
        boolean[] array=new boolean[max-min+1];
        for(int num:nums){
            array[num-min]=true;
        }
        for(int i=0;i<array.length;i++){
            if(!array[i]){
                ans.add(i+min);
            }
        }
        return ans;
    }
}
