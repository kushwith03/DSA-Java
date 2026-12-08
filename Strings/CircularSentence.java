package Strings;

import java.util.*;

// LeetCode #2490: Circular Sentence (Easy)
public class CircularSentence {
    public boolean isCircularSentence(String sentence) {
        // boolean flag=false;;
        // for(int i=0;i<sentence.length();i++){
        //     if(i<sentence.length() && sentence.charAt(i)==' '){
        //         flag=true;
        //         break;
        //     }
        // }
        // if(!flag){
        //     return sentence.charAt(0)==sentence.charAt(sentence.length()-1);
        // }
        if(sentence.charAt(0)!=sentence.charAt(sentence.length()-1)){
            return false;
        }
        for(int i=0;i<sentence.length();i++){
            if(i<sentence.length() &&sentence.charAt(i)==' '){
                if(sentence.charAt(i-1)!=sentence.charAt(i+1)){
                    return false;
                }
            }
        }
        return true;
    }
}
