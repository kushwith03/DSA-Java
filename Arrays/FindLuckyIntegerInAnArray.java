package Arrays;

import java.util.*;

// LeetCode #1394: Find Lucky Integer in an Array (Easy)
public class FindLuckyIntegerInAnArray {
    public int findLucky(int[] arr) {
        int[] count=new int[501];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int ans=-1;
        for(int i=500;i>=1;i--){
            if(count[i]==i){
                return i;
            }
        }
        return ans;
    }
}
