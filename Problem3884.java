/*
Problem 3884: First Matching Character From Both Ends

Approach:
1. Use two pointers, one starting from the beginning and the other from the end of the string
2. Compare the characters at both pointers
3. If they match, return the index of the left pointer
4. Otherwise, move both pointers towards the center
5. Return -1 if no matching character is found

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int j= s.length()-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)) return i;
            i++;
            j--;
        }
        return -1;
    }
}
