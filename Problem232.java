/*
Problem 232: Implement Queue using Stacks

Approach:
1. Use two stacks, input and output, to implement queue operations
2. Push new elements into the input stack
3. For pop() and peek(), transfer all elements from input to output if output is empty
4. Use output.pop() to remove the front element and output.peek() to access it
5. Maintain a size variable to check whether the queue is empty

Time Complexity: O(1) amortized for all operations
Space Complexity: O(n)
*/

class MyQueue {
    Stack<Integer> input;
    Stack<Integer> output;
    int size=0;
    public MyQueue() {
        input = new Stack<>();
        output = new Stack<>();
    }
    
    public void push(int x) {
        input.push(x);
        size++;
    }
    
    public int pop() {
       if(output.isEmpty())  while(!input.isEmpty()) output.push(input.pop());
       size--;
       return output.pop();
    }
    
    public int peek() {
        if(output.isEmpty())  while(!input.isEmpty()) output.push(input.pop());
        return output.peek();
    }
    
    public boolean empty() {
        return size==0;
    }
}
