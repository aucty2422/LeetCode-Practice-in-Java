/*
Problem 225: Implement Stack using Queues

Approach:
1. Use a Queue to implement the stack
2. In push(), insert the element into the queue and rotate the previous elements to move the newly added element to the front
3. In pop(), remove and return the front element of the queue
4. In top(), return the front element without removing it
5. In empty(), check if the queue is empty

Time Complexity:
Push: O(n)
Pop: O(1)
Top: O(1)
Empty: O(1)

Space Complexity: O(n)
*/

class MyStack {
    Queue<Integer> q;
    public MyStack() {
        q = new LinkedList<>();
    }
    
    public void push(int x) {
        q.offer(x);
        int size = q.size();
        for(int i=0;i<size-1;i++) q.offer(q.poll());

    }
    
    public int pop() {
        if(q.size()==0) return -1;
        return q.poll();
    }
    
    public int top() {
        if(q.size()==0) return -1;
        return q.peek();
    }
    
    public boolean empty() {
        return q.size()==0;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
