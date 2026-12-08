package BitManipulation;

import java.util.*;

// LeetCode #29: Divide Two Integers (Medium)
public class DivideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if(dividend==Integer.MIN_VALUE && divisor==-1){
            return Integer.MAX_VALUE;
        }
        return dividend/divisor;
    }
}
