package DynamicProgramming;

import java.util.*;

// LeetCode #354: Russian Doll Envelopes (Hard)
public class RussianDollEnvelopes {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
             } else {
                return Integer.compare(b[1], a[1]); 
            }       
        });
        int[] piles=new int[envelopes.length];
        int filledPiles=0;
        for(int i=0;i<envelopes.length;i++){
            // int j=0;
            // for(j=0;j<filledPiles;j++){
            //     if(piles[j] >=envelopes[i][1]){
            //         piles[j]=envelopes[i][1];
            //         break;
            //     }
            // }
            int height = envelopes[i][1];
            int pos=bs(piles,0,filledPiles,height);
            piles[pos]=height;
            if(filledPiles==pos){
                filledPiles++;
            }
        }
        return filledPiles;
    }
    public int bs(int[] piles,int low,int high,int k){
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(piles[mid]>=k){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}
