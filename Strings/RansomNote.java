package Strings;

import java.util.*;

// LeetCode #383: Ransom Note (Easy)
public class RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length()>magazine.length()){
            return false;
        }
        int[] map=new int[26];
        for(int i=0;i<magazine.length();i++){
            map[magazine.charAt(i)-'a']++;
        }
        for(int i=0;i<ransomNote.length();i++){
            map[ransomNote.charAt(i)-'a']--;
            if(map[ransomNote.charAt(i)-'a']<0){
                return false;
            }
        }
        return true;
    }
}
