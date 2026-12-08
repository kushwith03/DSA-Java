package Arrays;

import java.util.*;

// LeetCode #525: Contiguous Array (Medium)
public class ContiguousArray {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int prefixSum=0;
        int max=0;
        for(int i =0;i<nums.length;i++){
            prefixSum+=(nums[i]==0? -1: 1);
            if(map.containsKey(prefixSum)){
                max=Math.max(i-map.get(prefixSum),max);
            }else{
                map.put(prefixSum,i);
            }
        }
        return max;
    }
}
