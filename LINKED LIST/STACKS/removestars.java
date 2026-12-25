public import java.util.*;
class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0 ; i < s.length() ; i++){
            if(st.isEmpty()) st.push(s.charAt(i));
            else if (s.charAt(i) == '*') {
                st.pop();
            }
            else {
                st.push(s.charAt(i));
            }
        }
    char[] arr = new char[st.size()];
    int length = st.size();
    for(int i = length-1 ; i>= 0 ; i--){
        arr[i] = st.pop();
    }
    return new String(arr);
        
    }
} {
    
}
