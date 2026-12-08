package Math;

import java.util.*;

// LeetCode #258: Add Digits (Easy)
public class AddDigits {
    public static int recur(int num,int ans){
        if(num<10){
            return num;
        }
        while(num>0){
            int l=num%10;
            ans+=l;
            num/=10;
        }
        
        return recur(ans,0);
    }
    public int addDigits(int num) {
        int fa=recur(num,0);
        return fa;
    }
}
