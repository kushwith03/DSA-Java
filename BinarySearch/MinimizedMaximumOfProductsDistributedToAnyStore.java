package BinarySearch;

import java.util.*;

// LeetCode #2064: Minimized Maximum of Products Distributed to Any Store (Medium)
public class MinimizedMaximumOfProductsDistributedToAnyStore {

    public int minimizedMaximum(int n, int[] quantities) {
        int low=1;
        int high=0;
        for(int item : quantities){
            high=Math.max(high,item);
        }
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canDistribute(quantities,n,mid)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public boolean canDistribute(int[] quantities,int n,int k){
        long storesNeeded = 0;
        for (int q : quantities) {
            storesNeeded += (q + k - 1) / k;
            if(storesNeeded>n){
                return false;
            }
        }
        return storesNeeded <= n;
    }
}
