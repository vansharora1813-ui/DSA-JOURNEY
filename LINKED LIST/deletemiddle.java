class Solution {
    public ListNode deleteMiddle(ListNode head) {
        ListNode temp = head;
        if (head==null || head.next == null) return null;
        int size=0;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        temp = head;
        int k =size /2;
        for(int i = 1 ; i < k ; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}