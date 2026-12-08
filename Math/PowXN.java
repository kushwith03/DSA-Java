package Math;

import java.util.*;

// LeetCode #50: Pow(x, n) (Medium)
public class PowXN {
    public double myPow(double x, int n) {
        long N=n;
        n=Math.abs(n);
        if(N<0){
            return 1/solve(x,-N);
        }
        return solve(x,n);
    }
    public double solve(double x,long n){
        if(n==0){
            return 1;
        }
        double halfPow=solve(x,n/2);
        double pow=halfPow*halfPow;
        if(n%2==1){
            pow=pow*x;
        }
        return pow;
    }
}
