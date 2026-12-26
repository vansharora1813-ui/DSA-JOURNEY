import java.util.Stack;

public class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int[] ans = new int[n];
        st.push(heights[n-1]);
        for(int i = n-2 ; i >= 0 ; i--){
            int count = 0 ;
            while(!st.isEmpty() && st.peek() <= heights[i]){
                count ++;
                st.pop();
            }
            if (!st.isEmpty()) count++ ;
            ans[i] = count ; 
            st.push(heights[i]); //very very important line !
        }
        return ans ;
    }
} {
    
}
