package Math;

import java.util.*;

// LeetCode #2413: Smallest Even Multiple (Easy)
public class SmallestEvenMultiple {
    public int smallestEvenMultiple(int n) {
        if(n%2!=0){
            return n*2;
        }
        return n;
    }
}
