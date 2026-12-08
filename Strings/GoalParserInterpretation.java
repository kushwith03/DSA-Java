package Strings;

import java.util.*;

// LeetCode #1678: Goal Parser Interpretation (Easy)
public class GoalParserInterpretation {
    public String interpret(String command) {
        String ans="";
        for(int i=0;i<command.length();i++){
            if(command.charAt(i)!='(' && command.charAt(i)!=')'){
                ans+=command.charAt(i);
            }
            if(command.charAt(i)=='('&& command.charAt(i+1)==')'){
                ans+='o';
            }

        }
        return ans;

    }
}
