/*
Problem 1961: Check If String Is a Prefix of Array

Approach:
1. Use StringBuilder to concatenate the words one by one
2. After appending each word, compare the resulting string with the given string
3. If both strings match, return true
4. If no match is found after traversing all words, return false

Time Complexity: O(n * m)
Space Complexity: O(m)
*/

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            if(sb.toString().equals(s)) return true;
        }
        return false;

    }
}
