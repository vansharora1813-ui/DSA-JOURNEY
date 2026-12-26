public import java.util.*;

class StockSpanner {

    class Pair {
        int val;
        int index;

        Pair(int val, int index) {
            this.val = val;
            this.index = index;
        }
    }

    Stack<Pair> st;
    int i;

    public StockSpanner() {
        st = new Stack<>();
        i = 0;
    }

    public int next(int price) {

        while (!st.isEmpty() && st.peek().val <= price) {
            st.pop();
        }

        int span;

        if (st.isEmpty())
            span = i + 1;
        else
            span = i - st.peek().index;

        st.push(new Pair(price, i));
        i++;

        return span;
    }
} {
    
}
