public /**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prev = dummy;
        ListNode start = head;
        ListNode end  = head;
        ListNode next = null;
        int check = 1 ;
        while(end !=null){
            check = 1;
            for(int i = 1 ; i < k && end.next !=null ; i++){
                end = end.next;
                check++;
            } 
            next = end.next;
            //in this way we got a window between start and end to reverse !!
            if ( check == k ){
                prev.next = null;
                end.next = null; //isolating the k group ll ;

                ListNode previous = null;
                ListNode current = start;
                ListNode forward = null;
                while(current !=null){
                    forward = current.next;
                    current.next = previous;
                    previous = current;
                    current = forward;
                }

                //previous will give the head of reversed linked list !!
                prev.next = previous;
                start.next = next; // rearranged the reversed linked list in original linked list!
            }
            for(int i = 0 ; i < check ; i++){
                prev = prev.next;

            }
           start = next;
           end = start;
        }
    return dummy.next;

    }
} {
    
}
