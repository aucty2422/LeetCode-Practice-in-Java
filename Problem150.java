/*
Problem 150: Evaluate Reverse Polish Notation

Approach:
1. Use a stack to store the operands
2. Traverse the tokens array from left to right
3. If the current token is a number, convert it to an integer and push it onto the stack
4. If the current token is an operator, pop the top two elements from the stack
5. Perform the corresponding operation and push the result back onto the stack
6. Return the final element remaining in the stack

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String ch = tokens[i];
            if(ch.matches("-?\\d+")) st.push(Integer.parseInt(ch));
            else{
                int a = st.pop();
                int b = st.pop();

                if(ch.equals("+")) st.push(b+a);
                else if(ch.equals("-")) st.push(b-a);
                else if(ch.equals("*")) st.push(b*a);
                else if(ch.equals("/")) st.push(b/a);
            }
        }
        return st.pop();
    }
}
