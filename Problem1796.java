/*
Problem 1796: Second Largest Digit in a String

Approach:
1. Initialize two variables, maxi and smax, to -1 to track the largest and second largest digits
2. Traverse the string and check whether each character is a digit using Character.isDigit()
3. Convert the digit character into its integer value
4. If the current digit is greater than maxi, update smax with maxi and maxi with the current digit
5. Otherwise, if the current digit is smaller than maxi but greater than smax, update smax
6. Return smax as the second largest distinct digit

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int secondHighest(String s) {
        int maxi = -1;
        int smax = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(maxi<digit){
                    smax = maxi;
                    maxi=digit;
                }else if(digit>smax && digit!=maxi){
                    smax = digit;
                }
            }
        }
        return smax;
    }
}
