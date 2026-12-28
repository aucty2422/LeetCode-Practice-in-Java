/*
Problem 1004: Max Consecutive Ones III

Approach:
1. Use two pointers to maintain a sliding window and count the number of zeroes
2. Expand the window by moving the right pointer
3. If the number of zeroes exceeds k, shrink the window from the left until the count becomes valid
4. Update the maximum length of the window at each iteration

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0;
        int j=0;
        int zero = 0;
        int maxlen=0;
        while(j<nums.length){
            if(nums[j]==0) zero++;
            while(zero>k){
                if(nums[i]==0) zero--;
                i++;
            }
            maxlen=Math.max(maxlen,j-i+1);
            j++;
        }
        return maxlen;
    }
}
