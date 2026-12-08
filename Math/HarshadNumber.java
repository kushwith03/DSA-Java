package Math;

import java.util.*;

// LeetCode #3099: Harshad Number (Easy)
public class HarshadNumber {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int l=0;
        int num=x;
        while(x>0){
            l=x%10;
            sum+=l;
            x/=10     ;
        }
        if(num%sum==0){
            return sum;
        }
        return -1;
    }
}
