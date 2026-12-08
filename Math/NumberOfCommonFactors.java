package Math;

import java.util.*;

// LeetCode #2427: Number of Common Factors (Easy)
public class NumberOfCommonFactors {
    public int commonFactors(int a, int b) {
        int l=Math.abs(a-b);
        int count=0;
        if(a==b){
            l=a;    
        }
        for(int i=1;i<=l;i++){
            if(a%i==0 && b%i==0){
                count++;
            }
        }
        return count;
    }
}
