package DynamicProgramming;

import java.util.*;

// LeetCode #119: Pascal's Triangle II (Easy)
public class PascalSTriangleII {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(1);
        long ele=1;
        for(int col=1;col<=rowIndex;col++){
            ele=(ele*(rowIndex-col+1))/col;
            ans.add((int)ele);
        }
        return ans;
    }
}
