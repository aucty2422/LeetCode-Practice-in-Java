/*
Problem 2073: Time Needed to Buy Tickets

Approach:
1. Traverse the tickets array and calculate the time required for each person
2. For people before or at index k, add the minimum of their ticket count and tickets[k]
3. For people after index k, add the minimum of their ticket count and tickets[k] - 1
4. Return the total time required

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int time=0;
        for(int i=0;i<tickets.length;i++){
            if(i<=k) time+=Math.min(tickets[i],tickets[k]);
            else time+=Math.min(tickets[i],tickets[k]-1);
        }
        return time;
    }
}
