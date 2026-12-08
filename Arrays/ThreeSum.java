package Arrays;

import java.util.*;

// LeetCode #15: 3Sum (Medium)
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(nums);
        int j;
        int k;
        int sum;
        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            j=i+1;
            k=nums.length-1;
            while(j<k){
                sum=nums[i]+nums[j]+nums[k];
                if(sum==0){
                    ArrayList<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    ans.add(temp);
                    j++;
                    k--;
                    while(j<k &&nums[j]==nums[j-1]){
                        j++;
                    }
                    while(j<k &&nums[k]==nums[k+1]){
                        k--;
                    }
                }else if(sum<0){
                    j++;
                }else{
                    k--;
                }
            }
        }
        return ans;
        
    }
}
