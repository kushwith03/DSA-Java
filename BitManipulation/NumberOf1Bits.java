package BitManipulation;

import java.util.*;

// LeetCode #191: Number of 1 Bits (Easy)
public class NumberOf1Bits {
    public int hammingWeight(int n) {
        int count=0;
        int l;
        while(n>0){
            l=n&1;
            if(l==1){
                count++;
            }
            n=n>>1;
        }
        return count;
        
    }
}
