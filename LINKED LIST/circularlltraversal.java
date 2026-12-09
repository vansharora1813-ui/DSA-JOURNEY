import org.w3c.dom.Node;

public class Solution {
    public void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
} {
    
}
