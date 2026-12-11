class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {
        int sum = 0 ; 
        ListNode current = head;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode previous = dummy;
        while(current !=null){
            sum += current.val ; 
            if (sum == 0 ){
                previous.next = current.next;
                current = previous.next;
            }
            else {
                if ( current.next == null){
                    previous = previous.next;
                    current = previous.next;
                    sum = 0 ;
                }
                else{
                    current = current.next;
                }
            }
        }   
    return dummy.next;     
    }
}