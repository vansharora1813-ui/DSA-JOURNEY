import java.util.Stack;

public class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != 'c') {
                st.push(s.charAt(i));
            } else {
                if (st.size() < 2) return false;

                char top1 = st.pop();
                if (top1 != 'b') return false;

                char top2 = st.pop();
                if (top2 != 'a') return false;
            }
        }

        return st.isEmpty();
    }
} {
    
}
