import java.util.*;

public class previoussmallestelement {
    public static void main(String[] args) {
        int[] array = {4, 5, 2, 10, 8};
        int size = array.length;
        int[] answer = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < size; i++) {

            while (!st.isEmpty() && array[i] <= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                st.push(array[i]);
                answer[i] = -1;
            } else {
                answer[i] = st.peek();
                st.push(array[i]);
            }
        }

        System.out.println(Arrays.toString(answer));
    }
}