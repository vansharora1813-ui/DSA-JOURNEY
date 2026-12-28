public class dailytemperatures {
    
}
import java.util.*;
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Stack<Integer> st = new Stack<>();
        int[] answer = new int[n];   //this array we have to return !!
        for(int i = n-1 ; i >= 0 ; i--){
            while(!st.isEmpty() && temperatures[i] >= temperatures[st.peek()]){
                st.pop();
            }
            if ( st.isEmpty()) {
                st.push(i);
                answer[i] = 0 ; 
            }
            else if( temperatures[i] < temperatures[st.peek()]){
                answer[i] = st.peek()-i;
                st.push(i);
            }
        }
        return answer ; 
    }

    
}