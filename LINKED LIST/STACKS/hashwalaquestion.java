class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();
        for(int i = 0 ; i < s.length() ; i++){
              if (s.charAt(i) == '#'){
                if ( !st.isEmpty()) st.pop();
            }
            else {
                st.push(s.charAt(i));
            }
        }


        //now stack will contain string s after proccesing same with string t we have to do : 

        Stack<Character> st2 = new Stack<>();
        for(int i = 0 ; i < t.length(); i++){
            if (t.charAt(i) == '#'){
                if(!st2.isEmpty()){
                st2.pop(); }
            }
            else {
                st2.push(t.charAt(i));
            }
        }
        //now we have both the stacks after proccessing both strings now we just have to compare both and check :

        if(st.size() != st2.size()) return false ;
        int length = st.size();
        for(int i = 0 ; i < length ; i++){
            if(st.pop() != st2.pop()) return false ; 
        }
    return true;
    }
}