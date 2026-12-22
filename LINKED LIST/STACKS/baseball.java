import java.util.Stack;

class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < operations.length; i++) {
            String s = operations[i];

            if (s.equals("C")) {
                st.pop();
            }
            else if (s.equals("D")) {
                st.push(st.peek() * 2);
            }
            else if (s.equals("+")) {
                int top = st.pop();
                int secondtop = st.peek();
                int sum = top + secondtop;

                st.push(top);
                st.push(sum);
            }
            else {
                st.push(Integer.parseInt(s));
            }
        }

        int sum = 0;

        while (!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }
}