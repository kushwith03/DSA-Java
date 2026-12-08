package Math;

import java.util.*;

// LeetCode #507: Perfect Number (Easy)
public class PerfectNumber {
    public boolean checkPerfectNumber(int num) {
        int ans=1;
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num%i==0){
                ans+=i;
            }
        }
        if(ans==1){
            return false;
        }
        return num%ans==0;
        
    }
}
