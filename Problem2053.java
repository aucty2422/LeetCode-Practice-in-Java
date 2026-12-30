/*
Problem 2053: Kth Distinct String in an Array

Approach:
1. Use a LinkedHashMap to store the frequency of each string while maintaining insertion order
2. Traverse the map and count strings having a frequency of exactly 1
3. Return the kth distinct string when the count reaches k
4. Return an empty string if fewer than k distinct strings are found

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        String s = "";
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int cnt=0;
        for(Map.Entry<String,Integer> entry: map.entrySet()){
            if(entry.getValue()==1){
                cnt++;
                if(cnt==k) return entry.getKey();
            }
        }
        return s;

    }
}
