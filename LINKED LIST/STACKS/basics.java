package STACKS ; 
import java.util.*;
public class basics{
    public static void main(String[] args) {
        Stack <String> st = new Stack<>();
        System.out.println(st.isEmpty());
        st.push("VANSH");
        st.push("ARORA");
        st.push("SAKSHAM");
        st.push("GUPTA");
        System.out.println(st.size());
        System.out.println(st); //AS :- O(N) WE HAVE TO MAINTAIN EXTRA SPACE EVEN TO TRANSVERSE THE STACK
        st.pop(); //top ka element remove krdega
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop()); //print the topmost element !
        System.out.println(st.isEmpty());
    }   
}