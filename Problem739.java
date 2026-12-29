/*
Problem 739: Daily Temperatures

Approach:
1. Use a monotonic decreasing stack to store the indices of temperatures
2. Traverse the temperatures array from right to left
3. Pop indices from the stack while their temperatures are less than or equal to the current temperature
4. If the stack is empty, assign 0 to the current index; otherwise, calculate the difference between the indices
5. Push the current index onto the stack
6. Return the answer array

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[temperatures.length];
        for(int i=temperatures.length-1; i>=0 ; i--){
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i])
                st.pop();
            if(st.isEmpty()) ans[i]=0;
            else ans[i]=st.peek()-i;
            st.push(i);
        }
        return ans;
    }
}
