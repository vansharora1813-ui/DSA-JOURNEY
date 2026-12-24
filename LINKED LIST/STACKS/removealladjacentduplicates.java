public import java.util.Stack;

class Solution {
    public String removeDuplicates(String s, int k) {

        Stack<Character> st = new Stack<>();
        Stack<Integer> freq = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ele = s.charAt(i);

            if (st.isEmpty() || ele != st.peek()) {
                st.push(ele);
                freq.push(1);
            } else {
                int pushing = freq.pop() + 1;

                if (pushing == k) {
                    st.pop();
                } else {
                    freq.push(pushing);
                }
            }
        }

        // Construct the result
        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            char ele = st.pop();
            int count = freq.pop();

            for (int i = 0; i < count; i++) {
                ans.append(ele);
            }
        }

        return ans.reverse().toString();
    }
} {
    
}
