public class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy = new ListNode (-1);
        int value = 0;
        ListNode temp = dummy;
        ListNode start = head;
        ListNode end = head.next;
        while(end != null){
            if (start.val == 0 && end.val == 0 ){
                if (start == end){
                    ListNode temporary = new ListNode ( value );
                    temp.next = temporary;
                    temp=temp.next;
                    start = end;
                    end = end.next;
                    value = 0;
                }
                else{
                    start = start.next;
                    value += start.val;
                }
            }
            else if ( start.val == 0 && end.val != 0){
                end = end.next;
            }
            else {
                start=start.next;
                value += start.val;
            }
        }     
    temp.next = null;
    return dummy.next;  
    }
} {
    
}
