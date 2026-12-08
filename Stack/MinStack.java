package Stack;

import java.util.*;

// LeetCode #155: Min Stack (Medium)
public class MinStack {
    private Stack<ArrayList<Integer>> stack=new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        ArrayList<Integer> pair=new ArrayList<>();
        if(stack.isEmpty()){
            pair.add(val);
            pair.add(val);
            stack.push(pair);
            return;
        }
        pair.add(val);
        pair.add(Math.min(val,stack.peek().get(1)));
        stack.add(pair);

    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek().get(0);
    }
    
    public int getMin() {
         return stack.peek().get(1);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
