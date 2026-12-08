package Arrays;

import java.util.*;

// LeetCode #2614: Prime In Diagonal (Easy)
public class PrimeInDiagonal {
    public int diagonalPrime(int[][] nums) {
        int max=1;
        int flag=0;
        int f=0;
        int aa=0;
        for(int i=0;i<nums.length;i++){
            flag=1;
            for(int j=2;j<=Math.sqrt(nums[i][i]);j++){
                if(nums[i][i]%j==0){
                    flag=0;
                }
            }
            if(flag==1 && nums[i][i]>max){
                max=nums[i][i];
                aa=1;
            }
        }
        for(int a=0;a<nums.length;a++){
            f=1;
            for(int b=2;b<=Math.sqrt(nums[a][nums.length-1-a]);b++){
                if(nums[a][nums.length-1-a]%b==0 ){
                    f=0;
                }
            }
            if(f==1 && nums[a][nums.length-1-a] > max){
                max=nums[a][nums.length-1-a];
                aa=1;
            }
        }
        if(aa==0){
        return 0;
        }
        return max;
    }
}
