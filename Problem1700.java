/*
Problem 1700: Number of Students Unable to Eat Lunch

Approach:
1. Count the number of students preferring 0 and 1
2. Traverse the sandwiches array in order
3. If the current sandwich is 0, decrement the zero count if available; otherwise, stop
4. If the current sandwich is 1, decrement the one count if available; otherwise, stop
5. Return the sum of the remaining zero and one counts

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int zero = 0;
        int one = 0;
        for(int i=0;i<students.length;i++){
            if(students[i]==0) zero++;
            else one++;
        }

        for(int i=0; i<sandwiches.length; i++){
            if(sandwiches[i]==0){
                if(zero>0) zero--;
                else break;
            }else{
                if(one>0) one--;
                else break;
            }
        }
        return zero+one;
    }
}
