import java.util.*;

public class ngepractice {
    public static void main(String[] args) {
        int[] arr = {1, 8, 3, 5, 2, 1, 6, 4};
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        st.push(arr[n - 1]);
        ans[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {

            while (!st.isEmpty() && arr[i] >= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }

            st.push(arr[i]);
        }

        System.out.println(Arrays.toString(ans));
    }
}