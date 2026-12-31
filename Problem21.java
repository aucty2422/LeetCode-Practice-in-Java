/*
Problem 21: Merge Two Sorted Lists

Approach:
1. Create a dummy node to simplify the merging process and maintain a tail pointer
2. Use two pointers to traverse both sorted linked lists
3. Compare the values of both nodes and attach the smaller node to the merged list
4. Move the corresponding pointer forward and update the tail pointer
5. Attach the remaining nodes once either list becomes empty
6. Return dummy.next as the head of the merged linked list

Time Complexity: O(n + m)
Space Complexity: O(1)
*/

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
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
}
