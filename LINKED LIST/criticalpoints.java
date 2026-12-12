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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] ans = {-1,-1} ;
        int idx = 1 , firstidx = -1 , lastidx = -1 , minDistance = Integer.MAX_VALUE;
        ListNode a = head;
        ListNode b = a.next;
        ListNode c = b.next;
        if (c == null) return ans;
        while( c!=null){
            if (( b.val > a.val && b.val > c.val) || ( b.val < a.val && b.val < c.val)){
                if (firstidx == -1){
                    firstidx = idx;
                    }
                if ( lastidx != -1 ){
                     int distance = idx - lastidx;
                    minDistance = Math.min(distance , minDistance);
                }
            lastidx = idx;
            }
                a=a.next;
                b=b.next;
                c=c.next;
                idx++;

        }

        int maxDistance = lastidx-firstidx;
        if (maxDistance == 0) maxDistance = -1;
        if ( minDistance == Integer.MAX_VALUE) minDistance = -1;
        ans[0] = minDistance;
        ans[1] = maxDistance;
        return ans;

        
    }
} {
    
}
