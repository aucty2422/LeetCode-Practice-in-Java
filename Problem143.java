/*
Problem 143: Reorder List

Approach:
1. Find the middle of the linked list using slow and fast pointers
2. Split the list into two halves by setting slow.next to null
3. Reverse the second half of the linked list iteratively
4. Use two pointers to traverse both halves
5. Alternately merge nodes from the first and reversed second half
6. Update the links carefully to achieve the required ordering

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public void reorderList(ListNode head) {
        //find middle 
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast = fast.next.next;
        }

        // reverse
        ListNode temp = slow.next;
        slow.next = null;
        ListNode back = null;
        while(temp!=null){
            ListNode front = temp.next;
            temp.next = back;
            back = temp;
            temp = front;
        }

        //merge
        ListNode head1 = head;
        ListNode head2 = back;

        while(head2!=null){
            ListNode head1_next = head1.next;
            ListNode head2_next = head2.next;

            head1.next = head2;
            head2.next = head1_next;

            head1=head1_next;
            head2=head2_next;
        }
    }
}
