package Strings;

import java.util.*;

// LeetCode #771: Jewels and Stones (Easy)
public class JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        int[] map=new int[256];
        for(int i=0;i<jewels.length();i++){
            char curr=jewels.charAt(i);
            map[curr]++;
        }
        int ans=0;
        for(int i=0;i<stones.length();i++){
            char curr=stones.charAt(i);
            if(map[curr]>=1){
                ans++;
            }
        }
        return ans;
    }
}
