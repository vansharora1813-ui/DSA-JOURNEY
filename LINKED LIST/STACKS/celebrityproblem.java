import java.util.Stack;

public class Solution {
    public int celebrity(int mat[][]) {
        // code here
        int n = mat.length;
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i < n ; i++){
            st.push(i);
        }
        while(st.size()>1){
            int a = st.pop();
            int b = st.pop();
            boolean aFlag = true ; 
            boolean bFlag = true ; 
            if ( mat[a][b] == 1 )   {
                aFlag = false;
            }  // a to celeb nahi hua 
            else {  
                bFlag = false;// b celeb nahi hua..
            }
            if ( mat[b][a] == 1 )   {
                bFlag = false;
            }  // b to celeb nahi hua 
            else { 
                aFlag = false;// a celeb nahi hua..
            }
            
            if ( aFlag == true) st.push(a);
            if ( bFlag == true ) st.push(b);
        }
        if ( st.size() == 0 )return -1 ;
        int celeb = st.pop();
        for ( int i = 0 ; i < n ; i++){
            if (celeb == i) continue ;
            if ( mat[celeb][i] == 1) return -1;
        }
         for ( int i = 0 ; i < n ; i++){
            if (celeb == i) continue ;
            if ( mat[i][celeb] == 0) return -1;
        }
    return celeb ;
    }
} {
    
}
