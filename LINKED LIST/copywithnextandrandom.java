/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        if (head == null) return null ; 
        // step :- 1 creating a deep copy of original linked list !!
        Node head2 = deepcopy(head);
        // step :- 2 alternatingly connecting both the linked lists !
        merge(head,head2);
        //step 03 :- assigning random pointers !!
        randomPointers(head);
        //step 04 :- seperate the lists !
        seperate(head);
        return head2;
        
    }

    public Node deepcopy(Node head){
        Node dummy = new Node(-1);
        Node temp1 = head;
        Node temp2 = dummy;
        while(temp1!=null){
            Node temporary = new Node(temp1.val);
            temp2.next = temporary;
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return dummy.next;
}

    public void merge(Node head , Node head2){
        Node dummy = new Node(-1);
        Node temp = dummy;
        Node temp2 = head2;
        Node temp1 =  head;
        while(temp1 !=null && temp2!=null){
            temp.next = temp1;
            temp1 = temp1.next;
            temp = temp.next;
            temp.next = temp2;
            temp2 = temp2.next;
            temp = temp.next;
        }
    }

    public void randomPointers(Node head){
        Node temp1 = head;
        Node temp2 = head.next;
        while(temp1 !=null ){
            if (temp1.random == null ) temp2.random = null;
            else{
            temp2.random = temp1.random.next;
            }
            temp1 = temp1.next.next;
            if (temp2.next != null) temp2=temp2.next.next;
        }
    }

    public void seperate(Node head){
        Node dummy1 = new Node(-1);
        Node dummy2 = new Node(-1);
        Node temp1 = dummy1;
        Node temp2 = dummy2;
        Node temp = head;
        while(temp !=null){
            temp1.next = temp;
            temp=temp.next;
            temp1=temp1.next;
            temp2.next = temp;
            temp=temp.next;
            temp2=temp2.next;
        }
        temp1.next = null;
    }

    }
