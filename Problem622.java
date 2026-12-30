/*
Problem 622: Design Circular Queue

Approach:
1. Use an array to implement the circular queue with front, rear, and size variables
2. Initialize front to 0 and rear to -1
3. In enQueue(), check if the queue is full, then update rear using modulo to insert the element circularly
4. In deQueue(), check if the queue is empty, then update front using modulo to remove the front element
5. Use Front() and Rear() to return the respective elements, or -1 if the queue is empty
6. Use isEmpty() and isFull() to check the queue status using the size variable

Time Complexity: O(1) for all operations
Space Complexity: O(k)
*/

class MyCircularQueue {

    int[] q;
    int front;
    int rear;
    int size;
    public MyCircularQueue(int k) {
        q = new int[k];
        front = 0;
        rear = -1;
        size=0;
    }
    
    public boolean enQueue(int value) {
        if(size==q.length) return false;
        rear=(rear+1)%q.length;
        q[rear]=value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(size==0) return false;
        front=(front+1)%q.length;
        size--;
        return true;
    }
    
    public int Front() {
        if(size==0) return -1;
        int val = q[front];
        return val;
    }
    
    public int Rear() {
        if(size==0) return -1;
        return q[rear];
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==q.length;
    }
}
