package Arrays;

import java.util.*;

// LeetCode #2114: Maximum Number of Words Found in Sentences (Easy)
public class MaximumNumberOfWordsFoundInSentences {
    public int mostWordsFound(String[] sentences) {
        
        int max=Integer.MIN_VALUE;
        
        for(int i=0;i<sentences.length;i++){
            int count=1;
            for(int j=0;j<sentences[i].length();j++){
                if(sentences[i].charAt(j)==' '){
                    count++;
                }
                if(count>max){
                    max=count;
                }
            }

        }
        return max;
        
    }
}
