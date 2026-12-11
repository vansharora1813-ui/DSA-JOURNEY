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
    public ListNode doubleIt(ListNode head) {
        ListNode head2 = reverse(head);
        ListNode temp2 = head2;
        ListNode dummy = new ListNode(-1);
        ListNode temporary = dummy;
        int insert;
        int carry = 0 ;
        while ( temp2 != null){
             insert = (temp2.val) * 2 + carry;
            if (insert > 9){
                insert = insert % 10;
                carry = 1;
            }
            else carry = 0 ;
            ListNode a = new ListNode(insert);
            temporary.next = a;
            temporary = temporary.next;
            temp2 = temp2.next;
        }      
        if (carry != 0 ){
            ListNode finalllee = new ListNode(carry);
            temporary.next = finalllee;
            temporary = temporary.next;

        }
        ListNode final11 = reverse(dummy.next);  
        return final11;
    }
    public ListNode reverse(ListNode head){
        ListNode current = head;
        ListNode prev= null;
        ListNode forward = null;
        while(current !=null){
            forward = current.next;
            current.next = prev;
            prev = current;
            current = forward;
        }
        return prev;
    }
} {
    
}
