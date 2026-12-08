package Strings;

import java.util.*;

// LeetCode #1108: Defanging an IP Address (Easy)
public class DefangingAnIPAddress {
    public String defangIPaddr(String address) {
        String ans="";
        int k=0;
        for(int i=0;i<address.length();i++){
            if(address.charAt(i)=='.'){
                ans+="[.]";
                i++;
            }
            ans+=address.charAt(i);
        }
        return ans;
        
    }
}
