/**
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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode dummy1 = new ListNode(-1);
        dummy1.next = head;
        ListNode prev = dummy1; //previous ko grouplength se bhdana hai !!
        int strtidx = 1;
        ListNode start = head;
        ListNode end = head;
        int endidx = 1;
        int length = 0;
        int groupSize = 1;
        ListNode next = null;

        while(end != null){
            for(int i = 1; i < groupSize && end.next != null; i++){
                end = end.next;
                endidx++;
            }

            length = endidx - strtidx + 1;
             next = end.next;

            if(length % 2 == 0){
                prev.next = null;
                end.next = null; //isolating the linked list to be reversed !!
                ListNode current = start;
                ListNode previous = null;
                ListNode forward = null;
                while(current !=null){
                    forward = current.next;
                    current.next = previous;
                    previous=current;
                    current=forward;
                } 
                 //the reversed linked list will be with prev !
                 prev.next = previous;
                 start.next = next;
            }

            start = next;
            strtidx = endidx + 1;
            endidx = strtidx;
            end = start;
            for(int i = 0 ; i < length ; i++){
                prev=prev.next; //after each iteration for my reversal logic !
            }
            groupSize = length + 1;
            length = 0;
        }

        return head;
    }
} how much code i have did ?