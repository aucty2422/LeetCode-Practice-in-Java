/*
Problem 496: Next Greater Element I

Approach:
1. Use a monotonic decreasing stack to find the next greater element for each element in nums2
2. Traverse nums2 from right to left
3. Pop elements from the stack while they are smaller than or equal to the current element
4. If the stack is empty, store -1 in the HashMap; otherwise, store the top element as the next greater element
5. Push the current element onto the stack
6. Traverse nums1 and use the HashMap to store the corresponding next greater elements in the answer array

Time Complexity: O(n + m)
Space Complexity: O(n)
*/

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        int idx=nums2.length-1;
        for(int i=nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            } 
            if(st.isEmpty()) map.put(nums2[i],-1);
            else map.put(nums2[i],st.peek());
            idx--;
            st.push(nums2[i]);
        }

        int[] ans = new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);
        }
        return ans;

    }
}
