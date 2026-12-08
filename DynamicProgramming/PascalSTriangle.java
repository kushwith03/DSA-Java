package DynamicProgramming;

import java.util.*;

// LeetCode #118: Pascal's Triangle (Easy)
public class PascalSTriangle {
    public ArrayList<Integer> row(int row){
        int ans=1;
        ArrayList<Integer> rowAns=new ArrayList<>();
        rowAns.add(1);
        for(int col=1;col<row;col++){
            ans=(ans*(row-col))/col;
            rowAns.add(ans);
        }
        return rowAns;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            ans.add(row(i));
        }
        return ans;       
    }
}
