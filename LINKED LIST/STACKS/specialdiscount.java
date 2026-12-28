
import java.util.*;
class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> st = new Stack<>();
        int[] answer = new int[prices.length];
        for(int i = prices.length-1 ; i >= 0 ; i--){
            while(!st.isEmpty() && prices[i] < st.peek()){
                st.pop();
            }
            if ( st.isEmpty()) {
                st.push(prices[i]);
                answer[i] = st.peek();
            }
            else{
                int calculate = prices[i] - st.peek();
                answer[i] = calculate; 
                st.push(prices[i]);
            }
        }
       return answer ; 

        
    }
}
