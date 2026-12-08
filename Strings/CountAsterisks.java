package Strings;

import java.util.*;

// LeetCode #2315: Count Asterisks (Easy)
public class CountAsterisks {
    public int countAsterisks(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='*'){
                count++;
            }
            if(s.charAt(i)=='|'){
                i++;
                while(s.charAt(i)!='|'){
                    i++;
                }
            }
        }
        return count;
        
    }
}
