package Arrays;

import java.util.*;

// LeetCode #2942: Find Words Containing Character (Easy)
public class FindWordsContainingCharacter {
    public List<Integer> findWordsContaining(String[] words, char x) {
        ArrayList<Integer> ans=new ArrayList<>();
        int indexi=0;
        for(int i=0;i<words.length;i++){
            String current=words[i];
            for(int j=0;j<current.length();j++){
                char letter=current.charAt(j);
                if(letter==x){
                    ans.add(i);
                    indexi++;
                    break;
                }
                
            }
        }
        return ans;
        
    }
}
