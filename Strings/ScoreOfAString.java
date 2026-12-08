package Strings;

import java.util.*;

// LeetCode #3110: Score of a String (Easy)
public class ScoreOfAString {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=0;i<(s.length())-1;i++){
            int val=0;
            val=s.charAt(i)-s.charAt(i+1);
            sum+= Math.abs(val);
        }
        return sum;
    }
}
