// // package STACKS ;
// // import java.util.*;

// // public class traversing{
// //     public static void main(String[] args) {
// //         Stack <Integer> st = new Stack<>();
// //         st.push(10);
// //         st.push(20);
// //         st.push(40);
// //         st.push(50);
// //         System.out.println(st.size());
// //         //how to transverse the stack..
// //         //we have to make a new stack where we will store elements while traversing..
// //         Stack <Integer> st2 = new Stack<>();
// //         while(!st.isEmpty()){
// //             int TOP = st.pop();
// //             System.out.print(TOP + " ");
// //             st2.push(TOP);
            
// //         } //top to bottom printing !

// //         System.out.println();

// //         while(!st2.isEmpty()){
// //             int TOP = st2.pop();
// //             System.out.print(TOP + " ");
// //             st.push(TOP);
// //         }   //printing from bottom to top and inserting elements again in original stack !
        
// //     }
    
// // }


// //REVERSING A STACK :- 


// package STACKS ;
// import java.util.*;

// public class traversing{
//     public static void main(String[] args) {
//         Stack <Integer> st = new Stack<>();
//         st.push(30);
//         st.push(40);
//         st.push(50);
//         st.push(60);
//         st.push(70);
//         // System.out.print(st);

//         Stack <Integer> st2 = new Stack<>();
//         while(!st.isEmpty()){
//             st2.push(st.pop());
//         }

//         // System.out.println(st2);

//         Stack <Integer> st3 = new Stack<>();
//         while (!st2.isEmpty()){
//             st3.push(st2.pop());
//         }
//         // System.out.println(st3);

//         while (!st3.isEmpty()){
//             st.push(st3.pop());
//         }
//         System.out.println(st);
//     }
// }


// package STACKS;
// import java.util.*;
// public class traversing{
//     public static void main(String[] args) {
//         Stack <Integer> st = new Stack<>();
//         st.push(10);
//         st.push(20);
//         st.push(30);
//         st.push(40);
//         System.out.println(st);
//         int[] arr = new int[st.size()];
//         int j = 0 ;
//         while(!st.isEmpty()){
//             arr[j] = st.pop();
//             j++;
//         }

//         for(int i = 0 ; i < arr.length ; i++){
//             st.push(arr[i]);
//         }
//     System.out.print(st);
//     }
// }


//push element at bottom recursively..

// package STACKS ;
// import java.util.* ;
// public class traversing{
//     public static void main(String[] args) {
//         Stack <Integer> st = new Stack<>();
//         st.push(10);
//         st.push(20);
//         st.push(30);
//         st.push(40);
//         st.push(50);

//         // System.out.println(st);
//         recursivelyreverse(st);
//         System.out.println(st);
//     }

    // public static void pushAtBottom(Stack<Integer> st , int ele){
    //     int element = ele;
    //     if (st.isEmpty()) {
    //         st.push(element);
    //         return ;
    //     }

    //     int top = st.pop();
    //     pushAtBottom(st, element);
    //     st.push(top);
    // }


    //reversing the stack recursively !!
//     public static void recursivelyreverse(Stack <Integer> st ){
//          if(st.isEmpty()) return;
//          int TOP = st.pop();
//         recursivelyreverse(st);
//         recursivelyreverse(st);
//         st.push(TOP);
//     }

// }