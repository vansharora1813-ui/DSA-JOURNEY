

public class reverseadoublylinkedlist {

    
}
//using 3 pointers standard method : 

// class Solution {
//     public Node reverse(Node head) {
//         // code here
//         Node previous = null;
//         Node current = head;
//         Node forward = null;
//         while(current !=null){
//             forward = current.next;
//             current.next = previous;
//             current.prev = forward;
//             previous = current;
//             current = forward;
//         }
//     return previous;
        
//     }
// }


//using two pointers dedicated method : 


// class Solution {
//     public Node reverse(Node head) {
//         if (head.next == null) return head;
//     //     // code here
//     //     Node previous = null;
//     //     Node current = head;
//     //     Node forward = null;
//     //     while(current !=null){
//     //         forward = current.next;
//     //         current.next = previous;
//     //         current.prev = forward;
//     //         previous = current;
//     //         current = forward;
//     //     }
//     // return previous;
//     Node temp = null;
//     Node current = head;
//     while(current!=null){
//         temp = current.prev;
//         current.prev = current.next;
//         current.next = temp;
//         current = current.prev;
//     }
//     return temp.prev ;
        
//     }
// }
