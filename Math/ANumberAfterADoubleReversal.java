package Math;

import java.util.*;

// LeetCode #2119: A Number After a Double Reversal (Easy)
public class ANumberAfterADoubleReversal {
    public boolean isSameAfterReversals(int num) {
        if(num==0){
            return true;
        }
        int l=num%10;
        if(l==0){
            return false;
        }
        return true;   
    }
}
