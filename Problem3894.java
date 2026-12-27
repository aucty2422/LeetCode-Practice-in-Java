/*
Problem 3894: Traffic Signal Color

Approach:
1. Initialize the result as "Invalid"
2. Check the timer value and assign the corresponding signal color
3. Return "Invalid" for all other values

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public String trafficSignal(int timer) {
        String s ="Invalid";
        if(timer==0) s="Green";
        else if(timer==30) s="Orange";
        else if(30<timer && timer<=90 ) s = "Red";
        return s;
    }
}
