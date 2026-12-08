package Math;

import java.util.*;

// LeetCode #9: Palindrome Number (Easy)
public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int ans=x;
        int a=0;
        int l;
        while(x>0){
            l=x%10;
            a=a*10+l;
            x/=10;
        }
        if(ans==a){
            return true;
        }
        return false;
        
    }
}
