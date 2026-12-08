package BitManipulation;

import java.util.*;

// LeetCode #342: Power of Four (Easy)
public class PowerOfFour {
    public boolean isPowerOfFour(int n) {
        if(n==1 || n==4 || n==16 || n==64){
            return true;
        }else if(n<=0 || n%4!=0 || n%16!=0 || n%64!=0 ){
            return false;
        }
        for(int i=0;i<=Math.sqrt(Math.sqrt(n));i++){
            if(n==Math.pow(4,i)){
                return true;
            }
        }
        return false;
    }
}
