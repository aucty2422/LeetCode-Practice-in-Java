/*
Problem 3842: Toggle Light Bulbs

Approach:
1. Sort the bulbs to group identical bulb numbers together
2. Use a counter to track the frequency of each bulb
3. Before moving to the next bulb, check if the current frequency is odd
4. If the frequency is odd, add the bulb to the answer list; otherwise, skip it
5. Check the frequency of the last bulb and add it if it is odd

Time Complexity: O(n * log n)
Space Complexity: O(n)
*/

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Collections.sort(bulbs);
        List<Integer> ans = new ArrayList<>();
        int cnt=0;
        int ele = bulbs.get(0);
        for(int i=0;i<bulbs.size();i++){
            if(bulbs.get(i)==ele) cnt++;
            else{
                if(cnt%2!=0) ans.add(ele);
                ele=bulbs.get(i);
                cnt=1;
            }
        }
        if(cnt%2!=0) ans.add(ele);
        return ans;

    }
}
