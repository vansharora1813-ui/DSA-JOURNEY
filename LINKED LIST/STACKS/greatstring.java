import java.util.*;


class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        int size = s.length();
        for(int i = 0 ; i < size ; i ++){
            char ele = s.charAt(i);
            if ( st.isEmpty()) st.push(ele);
            else if ( ((ele - st.peek()) == 32) || ((st.peek() - ele)== 32) ){
                st.pop();
            }
            else{
                st.push(ele);
            }
        }  
    //now we have stack with required characters !
    int length = st.size();
    char[] arr = new char[st.size()];
    for(int i = length-1 ; i>= 0  ; i--){
        arr[i] = st.pop();
    }
    return new String(arr);

    }
}