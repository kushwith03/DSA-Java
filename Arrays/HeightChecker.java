package Arrays;

import java.util.*;

// LeetCode #1051: Height Checker (Easy)
public class HeightChecker {
    public int heightChecker(int[] heights) {
        int[] temp=new int[heights.length];
        for(int i=0;i<heights.length;i++){
            temp[i]=heights[i];
        }
        Arrays.sort(temp);
        int count=0;
        for(int i=0;i<heights.length;i++){
            if(heights[i]!=temp[i]){
                count++;
            }
        }
        return count;
        
    }
}
