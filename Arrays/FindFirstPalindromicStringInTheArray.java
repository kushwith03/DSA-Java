package Arrays;

import java.util.*;

// LeetCode #2108: Find First Palindromic String in the Array (Easy)
public class FindFirstPalindromicStringInTheArray {
    public String firstPalindrome(String[] words) {
        int flag;
        String str="";
        for(int i=0;i<words.length;i++){
            flag=1;
            int j=0;
            while(j<words[i].length()/2){
                if(words[i].charAt(j)!=words[i].charAt(words[i].length()-1-j)){
                    flag=0;
                }
                j++;
            }
            if(flag==1){
                return words[i];
            }
        }
        return str;
        
    }
}
