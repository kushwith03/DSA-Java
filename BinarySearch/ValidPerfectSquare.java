package BinarySearch;

import java.util.*;

// LeetCode #367: Valid Perfect Square (Easy)
public class ValidPerfectSquare {
    public boolean isPerfectSquare(int num) {
        // for(long i=1;i<num;i++){
        //     if(i*i>num){
        //         return false;
        //     }
        //     if(i*i==num){
        //         return true;
        //     }
            
        // }
        // return true;
        long low=0;
        long high=num;
        long mid;
        while(low<=high){
            mid=low+(high-low)/2;
            if(mid*mid==num){
                return true;
            }else if(mid*mid>num){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return false;
    }
}
