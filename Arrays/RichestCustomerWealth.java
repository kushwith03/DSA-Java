package Arrays;

import java.util.*;

// LeetCode #1672: Richest Customer Wealth (Easy)
public class RichestCustomerWealth {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        for(int i=0;i<accounts.length;i++){
            int w=0;
            for(int j=0;j<accounts[0].length;j++){
                w+=accounts[i][j];
                if(w>max){
                    max=w;
                }   
            }
        }
        return max;
        
    }
}
