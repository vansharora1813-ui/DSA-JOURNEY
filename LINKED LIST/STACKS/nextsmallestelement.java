import java.util.*;

public class nextsmallestelement {
    public static void main(String[] args) {

        int[] array = {4, 5, 2, 10, 8};
        int size = array.length;
        int[] answer = new int[size];

        Stack<Integer> st = new Stack<>();

        for (int i = size - 1; i >= 0; i--) {

            while (!st.isEmpty() && array[i] <= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                answer[i] = -1;
            } else {
                answer[i] = st.peek();
            }

            st.push(array[i]);
        }

        System.out.println(Arrays.toString(answer));
    }
}