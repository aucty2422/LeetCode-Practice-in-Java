/*
Problem 19: Remove Nth Node From End of List

Approach:
1. Initialize two pointers, fast and slow, at the head
2. Move the fast pointer n steps ahead to maintain a gap of n nodes
3. If fast becomes null, the head node needs to be removed, so return head.next
4. Move both pointers forward until fast reaches the last node
5. Update slow.next to skip the node that needs to be removed
6. Return the updated head

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head;
        for(int i=0;i<n;i++) fast = fast.next;

        if(fast==null) return head.next;

        ListNode slow = head;
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;

    }
}
