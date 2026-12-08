package BinarySearch;

import java.util.*;

// LeetCode #1760: Minimum Limit of Balls in a Bag (Medium)
public class MinimumLimitOfBallsInABag {
    public int minimumSize(int[] nums, int maxOperations) {
        int low = 1;
        int high = 0;
        for (int num : nums) {
            high = Math.max(high, num);
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canDivide(nums, maxOperations, mid)) {
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;  
            }
        }
        return ans;
    }
    public boolean canDivide(int[] nums, int maxOperations, int targetMax) {
        long ops = 0;
        for (int x : nums) {
            ops += (x - 1) / targetMax;
            if (ops > maxOperations) {
                return false;
            }
        }
        return true;
    }
    
}
