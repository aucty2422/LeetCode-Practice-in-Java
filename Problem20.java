/*
Problem 20: Valid Parentheses

Approach:
1. Use a stack to store the corresponding closing brackets whenever an opening bracket is encountered
2. For every closing bracket, check if the stack is empty or if the top element doesn't match the current bracket
3. If either condition is true, return false
4. Otherwise, pop the matching closing bracket from the stack
5. Finally, return true if the stack is empty, ensuring all brackets are properly matched

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch: s.toCharArray()){
            if(ch=='(') st.push(')');
            else if(ch=='[') st.push(']');
            else if(ch=='{') st.push('}');
            else
                if(st.isEmpty() || st.pop()!=ch) return false;
            
        }
        return st.isEmpty();
    }
}
