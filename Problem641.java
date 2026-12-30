/*
Problem 641: Design Circular Deque

Approach:
1. Use a doubly linked list to implement the circular deque with front, rear, and size variables
2. In insertFront(), create a new node and link it before the current front
3. In insertLast(), create a new node and link it after the current rear
4. In deleteFront(), move the front pointer to the next node and update its previous pointer
5. In deleteLast(), move the rear pointer to the previous node and update its next pointer
6. Use getFront() and getRear() to retrieve the respective elements
7. Use isEmpty() and isFull() to check the deque status using the size and limit variables

Time Complexity: O(1) for all operations
Space Complexity: O(k)
*/

class Node{
    int data;
    Node prev,next;
    Node(int data){
        this.data=data;
        prev = null;
        next = null;
    }
    Node(int data,Node prev){
        this.data=data;
        this.prev = prev;
        this.next = null;
    }
    Node(int data,Node prev, Node next){
        this.data=data;
        this.prev = prev;
        this.next=next;
    }
}
class MyCircularDeque {
    int size;
    Node front = null;
    Node rear = null;
    int limit;
    public MyCircularDeque(int k) {
        size=0;
        limit=k;
    }
    
    public boolean insertFront(int value) {
        if(size==limit) return false;
        Node newNode = new Node(value);
        if(size==0) front=rear=newNode;
        else{
            newNode.next=front;
            front.prev=newNode;
            front = front.prev;
        }
        size++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if(size==limit) return false;
        Node newNode = new Node(value);
        if(size==0) front=rear=newNode;
        else{
            rear.next=newNode;
            newNode.prev=rear;
            rear=rear.next;
        }
        size++;
        return true;
    }
    
    public boolean deleteFront() {
        if(size==0) return false;
        if(size==1) front=rear=null;
        else{
            front=front.next;
            front.prev=null;
        }
        size--;
        return true;
    }
    
    public boolean deleteLast() {
        if(size==0) return false;
        if(size==1) front=rear=null;
        else{
            rear=rear.prev;
            rear.next=null;
        }
        size--;
        return true;
    }
    
    public int getFront() {
        if(size==0) return -1;
        return front.data;
    }
    
    public int getRear() {
        if(size==0) return -1;
        return rear.data;
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==limit;
    }
}

