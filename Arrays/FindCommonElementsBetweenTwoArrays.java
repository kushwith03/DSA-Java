package Arrays;

import java.util.*;

// LeetCode #2956: Find Common Elements Between Two Arrays (Easy)
public class FindCommonElementsBetweenTwoArrays {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int[] ans={0,0};
        int count1=0;
        int count2=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    count1++;
                    break;
                }
            }
        }
        for(int i=0;i<nums2.length;i++){
            for(int j=0;j<nums1.length;j++){
                if(nums2[i]==nums1[j]){
                    count2++;
                    break;
                }
            }
        }
        ans[0]=count1;
        ans[1]=count2;
        return ans;
        
    }
}
