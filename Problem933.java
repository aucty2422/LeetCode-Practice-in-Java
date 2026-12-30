/*
Problem 933: Number of Recent Calls

Approach:
1. Use a queue to store the timestamps of recent requests
2. Add the current timestamp to the queue
3. Remove timestamps that fall outside the range [t - 3000, t]
4. Return the size of the queue to get the number of recent requests

Time Complexity: O(1) amortized
Space Complexity: O(n)
*/

class RecentCounter {
    int counter = 0;
    Queue<Integer> q= new LinkedList<>();
  
    public RecentCounter() {      
    }
  
    public int ping(int t) {
        q.offer(t);
        while(q.peek()<t-3000) q.poll();
        return q.size();
    }
}
