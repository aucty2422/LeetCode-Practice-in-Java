/*
Problem 155: Min Stack

Approach:
1. Use a Pair class to store the value and minimum element at each stack position
2. During push, calculate the current minimum by comparing the new value with the previous minimum
3. Push the value along with its corresponding minimum into the stack
4. Use pop() to remove the top element
5. Use top() to return the top element and getMin() to return the minimum element in O(1) time

Time Complexity: O(1) for all operations
Space Complexity: O(n)
*/

class Pair {
    int value, currMini;

    Pair(int value, int currMini) {
        this.value = value;
        this.currMini = currMini;
    }
}

class MinStack {
    Stack<Pair> st;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int value) {
        if (st.isEmpty()) {
            st.push(new Pair(value, value));
        } else {
            int currMini = Math.min(st.peek().currMini, value);
            st.push(new Pair(value, currMini));
        }
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek().value;
    }

    public int getMin() {
        return st.peek().currMini;
    }
}
