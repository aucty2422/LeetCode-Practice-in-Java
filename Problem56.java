/*
Problem 56: Merge Intervals

Approach:
1. Sort the intervals based on their starting points
2. Add the first interval to the result list
3. Traverse the remaining intervals and compare each interval with the last interval in the result list
4. If they overlap, merge them by updating the ending point to the maximum of both ending points
5. Otherwise, add the current interval to the result list
6. Convert the result list into a 2D array and return it

Time Complexity: O(n * log n)
Space Complexity: O(n)
*/

class Solution {
    public int[][] merge(int[][] arr) {

        Arrays.sort(arr, (a,b) -> Integer.compare(a[0],b[0]));

        List<int[]> list = new ArrayList<>();
        list.add(arr[0]);

        for(int i=1; i<arr.length; i++) {
            int[] prev = list.get(list.size()-1);
            if(arr[i][0] <= prev[1]) {
                prev[1] = Math.max(prev[1], arr[i][1]);
            } 
            else {
                list.add(arr[i]);
            }
        }

        return list.toArray(new int[list.size()][]);
        
    }
}
