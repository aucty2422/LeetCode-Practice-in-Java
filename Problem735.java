/*
Problem 735: Asteroid Collision

Approach:
1. Use a stack to keep track of the surviving asteroids
2. Traverse the asteroids array and check for collisions when the current asteroid is moving left and the stack top is moving right
3. Calculate the sum of the colliding asteroids to determine which one survives
4. If the sum is zero, both asteroids are destroyed; if positive, the stack top survives; otherwise, pop the stack top and continue checking for further collisions
5. Push the current asteroid onto the stack if it survives
6. Convert the stack into an array and return the result

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<asteroids.length;i++){
        
            while(!st.isEmpty() && asteroids[i]<0 && st.peek()>0){
                int sum = asteroids[i] + st.peek();
                if(sum==0){
                    st.pop();
                    asteroids[i]=0;
                } else if(sum>0){
                    asteroids[i]=0;
                }else{
                    st.pop();
                }
            }
            if(asteroids[i]!=0) st.push(asteroids[i]);
        }

        int[] ans = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            ans[i]=st.pop();
        }
        return ans;

    }
}
