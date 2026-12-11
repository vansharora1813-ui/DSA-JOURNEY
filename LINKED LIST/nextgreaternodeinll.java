public class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp = head;
        int size = 0 ;
        int i = 0 ;
        while(temp!=null){
            temp=temp.next; //we got the size of linked list
            size++;
        }
        int[] arr = new int[size];

        ListNode current = head;
        ListNode forward = current.next;
        while(forward!=null){
            if (forward.val > current.val){
                arr[i] = forward.val;
                i++;
                current = current.next;
                forward = current.next;
            }
            else{
                if (forward.next == null){
                    arr[i] = 0 ;
                    i++;
                    current=current.next;
                    forward=current.next;
                }
                else{
                    forward = forward.next;
                }
            }
        }
        arr[i] = 0;
        return arr;
    }
} {
    
}
