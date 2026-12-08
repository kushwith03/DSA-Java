package Arrays;

import java.util.*;

// LeetCode #2951: Find the Peaks (Easy)
public class FindThePeaks {
    public List<Integer> findPeaks(int[] mountain) {
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=1;i<mountain.length-1;i++){
            if(mountain[i]>mountain[i-1] && mountain[i]>mountain[i+1]){
                ans.add(i);
            }
        }
        return ans;
        
    }
}
