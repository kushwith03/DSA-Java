package Arrays;

import java.util.*;

// LeetCode #1572: Matrix Diagonal Sum (Easy)
public class MatrixDiagonalSum {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        for(int i=0;i<mat.length;i++){
            sum+=mat[i][i];
            if(i!=mat.length-i-1){
            sum+=mat[i][mat.length-i-1];
            }
        }
        return sum;
    }
}
