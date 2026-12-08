package Strings;

import java.util.*;

// LeetCode #8: String to Integer (atoi) (Medium)
public class StringToIntegerAtoi {
    public int myAtoi(String s) {
        int i=0;
        boolean sign=true;
        long ans=0;
        if(s.length()==0){
            return 0;
        }
        while(i<s.length() && s.charAt(i)==' ' ){
            i++;
        }
        if(i>=s.length()){
            return 0;
        }
        if(s.charAt(i)=='-'){
            sign=false;
            i++;
        }else if(s.charAt(i)=='+'){
            i++;
        }
        int k;
        for(k=i;k<s.length();k++){
            if(s.charAt(k)<'0' || s.charAt(k)>'9'){
                return sign ? (int) ans : (int) -ans;
            }
            ans=ans*10+(s.charAt(k)-'0');
            if(ans>Integer.MAX_VALUE){
                return sign?Integer.MAX_VALUE:Integer.MIN_VALUE;
            }

        }
        return sign?(int)ans:(int)-ans;
















        // int i = 0;
        // int ans = 0;
        // boolean sign = true;
        // int maxDiv10 = Integer.MAX_VALUE / 10;
        // while (i < s.length() && s.charAt(i) == ' ') {
        //     i++;
        // }
        // if (i >= s.length()) {
        //     return 0;
        // }
        // if (s.charAt(i) == '-') {
        //     sign = false;
        //     i++;
        // } else if (s.charAt(i) == '+') {
        //     i++;
        // }
        // while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
        //     int digit = s.charAt(i) - '0';

        //     // Check if ans will overflow on next multiplication or addition
        //     if (ans > maxDiv10 || (ans == maxDiv10 && digit > 7)) {
        //         return sign ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        //     }
        //     ans = ans * 10 + digit;
        //     i++;
        // }
        // return sign ? ans : -ans;
    }
}
