package DynamicProgramming;

import java.util.*;

// LeetCode #70: Climbing Stairs (Easy)
public class ClimbingStairs {
    public int climbStairs(int n) {
        if(n<2){
            return 1;
        }
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    // public static int climb(int[] dp,int n){
    //     if(n==0 || n==1){
    //         return 1;
    //     }
    //     if(dp[n]!=0){
    //         return dp[n];
    //     }
    //     dp[n]=climb(dp,n-1)+climb(dp,n-2);
    //     return dp[n];
    // }

}
