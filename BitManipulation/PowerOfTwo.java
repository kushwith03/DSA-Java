package BitManipulation;

import java.util.*;

// LeetCode #231: Power of Two (Easy)
public class PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        if(n<=0){
            return false;
        }
        return (n&(n-1))==0;
    }
}
