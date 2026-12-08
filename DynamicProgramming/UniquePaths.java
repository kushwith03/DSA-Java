package DynamicProgramming;

import java.util.*;

// LeetCode #62: Unique Paths (Medium)
public class UniquePaths {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        return findByDp(m,n,0,0,dp);
    }
//     public int find(int x,int y,int m, int n){
//         if(x==m-1 && y== n-1){
//             return 1;
//         }else if(x==m || y==n){
//             return 0;
//         }
//         return find(x+1,y,m,n)+find(x,y+1,m,n);
//     }

    public int findByDp(int m,int n,int x,int y,int[][] dp ){
        if(x==m-1 && y==n-1){
            return 1;
        }else{
            if(x==m || y==n){
                return 0;
            }
        }
        if(dp[x][y]!=0){
            return dp[x][y];
        }
        dp[x][y]=findByDp(m,n,x+1,y,dp)+findByDp(m,n,x,y+1,dp);
        return dp[x][y];
    }
}
