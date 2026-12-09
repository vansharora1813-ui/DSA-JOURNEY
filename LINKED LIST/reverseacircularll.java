public class reverseacircularll {
    
}
class Solution {
    public Node reverseCircular(Node head) {
        // code here
        Node temp = head;
        while(temp.next !=head){
            temp=temp.next;
        }
        temp.next = null ; //this was the part of converting a circular ll to singly ll !!
        Node current = head;
        Node previous = null;
        Node forward = null;
        while(current!=null){
            forward = current.next;
            current.next = previous;
            previous = current;
            current = forward;
        }
        head.next = temp;
        return temp;
    }
}