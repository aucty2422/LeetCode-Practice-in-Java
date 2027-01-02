/*
Problem 148: Sort List

Approach:
1. Find the middle of the linked list using slow and fast pointers
2. Split the linked list into two halves by setting slow.next to null
3. Recursively sort both halves using merge sort
4. Merge the two sorted halves using a helper function
5. Use a dummy node and tail pointer to build the merged sorted list
6. Attach the remaining nodes once either list becomes empty
7. Return the merged sorted list

Time Complexity: O(n log n)
Space Complexity: O(log n) due to recursion
*/

class Solution {
    public ListNode mergeSort(ListNode list1, ListNode list2){
        if(list1==null) return list2;
        if(list2==null) return list1;
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        ListNode l1 = list1;
        ListNode l2 = list2;


        while(l1!=null && l2!=null){
            if(l1.val<=l2.val){
                tail.next = l1;
                tail = tail.next;
                l1 = l1.next;
            }else{
                tail.next=l2;
                tail=tail.next;
                l2=l2.next;
            }
        }

        tail.next=(l1!=null) ? l1 : l2;
        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null) return head;
        
        ListNode slow = head;
        ListNode fast = head;

        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode front = slow.next;
        slow.next=null;
        //remaining split
        ListNode list1 = sortList(head);
        ListNode list2= sortList(front);
        ListNode ans = mergeSort(list1,list2);
        return ans;
        
    }
}
