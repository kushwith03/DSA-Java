package Arrays;

import java.util.*;

// LeetCode #2089: Find Target Indices After Sorting Array (Easy)
public class FindTargetIndicesAfterSortingArray {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                ans.add(i);
            }else if(nums[i]>target){
                break;
            }
        }
        return ans;
    }
}
