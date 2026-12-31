/*
Problem 1791: Find Center of Star Graph

Approach:
1. Use a HashMap to maintain the frequency of nodes encountered in the first two edges
2. Traverse the first two rows and check whether a node has appeared more than once
3. Return the common node as the center of the star graph

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public int findCenter(int[][] arr) {
        int common = -1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                map.put(arr[i][j],map.getOrDefault(arr[i][j],0)+1);
                if(map.get(arr[i][j])>1) return arr[i][j];
            }
        }
        return -1;
    }
}
