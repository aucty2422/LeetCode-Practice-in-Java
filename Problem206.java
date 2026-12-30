/*
Problem 206: Reverse Linked List

Approach:
1. Use three pointers: temp, back, and front to reverse the linked list iteratively
2. Initialize back to null and temp to head
3. Store temp.next in front before changing the link
4. Reverse the current node's link by pointing temp.next to back
5. Move back to temp and temp to front
6. Continue until temp becomes null and return back as the new head

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode temp = head;
        ListNode back = null;
        while(temp!=null){
            ListNode front = temp.next;
            temp.next = back;
            back=temp;
            temp=front;
        }
        return back;
    }
}
