package Math;

import java.util.*;

// LeetCode #2520: Count the Digits That Divide a Number (Easy)
public class CountTheDigitsThatDivideANumber {
    public int countDigits(int num) {
        int temp;
        int val=0;
        int l;
        int hehe=num;
        while(num>0){
            l=num%10;
            if(hehe%l==0){
                val++;
            }
            num/=10;
        }
        return val;
    }
}
