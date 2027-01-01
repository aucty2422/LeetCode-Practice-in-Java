/*
Problem 25: Reverse Nodes in k-Group

Approach:
1. Calculate the length of the linked list
2. If the remaining length is less than k, return the head without reversing
3. Reverse the first k nodes iteratively using three pointers: temp, back, and front
4. Recursively reverse the remaining groups of k nodes
5. Connect the last node of the reversed group to the head of the recursively reversed list
6. Return back as the new head of the current reversed group

Time Complexity: O(n)
Space Complexity: O(n/k) due to recursion
*/

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        //find length
        ListNode temp = head;
        int len = 0;
        while(temp!=null){
            len++;
            temp = temp.next;
        }

        //check if len < k
        if(len<k) return head;

        //reverse group
        temp = head;
        ListNode back = null;
        for(int i=0;i<k;i++){
            ListNode front  = temp.next;
            temp.next= back;
            back = temp;
            temp = front;
        }

        //reverse remaining 
        ListNode newHead = reverseKGroup(temp,k);

        //connect 
        head.next = newHead;
        
        //return reversed group's head
        return back;

    }
}
