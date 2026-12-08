package Math;

import java.util.*;

// LeetCode #1281: Subtract the Product and Sum of Digits of an Integer (Easy)
public class SubtractTheProductAndSumOfDigitsOfAnInteger {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int prod=1;
        int l=0;
        while(n>0){
            l=n%10;
            sum+=l;
            prod*=l;
            n=n/10;    
        }
        return prod-sum;
    }
}
