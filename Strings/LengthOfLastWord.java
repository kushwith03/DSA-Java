package Strings;

import java.util.*;

// LeetCode #58: Length of Last Word (Easy)
public class LengthOfLastWord {
    public int lengthOfLastWord(String s) {
        int i=s.length()-1;
        int k=0;
        while(s.charAt(i)==' '){
            i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            i--;
            k++;
        }
        return k;
        
    }
}
