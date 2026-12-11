public class Solution {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode current = head;
        ListNode forward = current.next;
        while(forward!=null){
            int a = current.val;
            int b = forward.val;
            int value = gcd(a,b);
            ListNode finale = new ListNode(value);
            finale.next = forward;
            current.next = finale;
            current = forward;
            forward = current.next;
        }
    return head;
    }
    public int gcd(int a , int b){
        if (b == 0)  return a  ;
        return gcd(b, a%b);
    }
} {
    
}
