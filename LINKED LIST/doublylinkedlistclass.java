
class Node{
    int val;
    Node next;
    Node prev;
    Node(int val){
        this.val = val;
    }
}

class DoublyLinkedList{
    Node head;
    Node tail;
    int size;
    void insertAtHead(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
        temp.next = head;
        head.prev =temp;
        head = temp;
        }
        size ++;
    }
    void insertAtTail(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
    }
    void deleteAtHead(){
        if (head == null){
            System.out.println("HEAD CANT BE DELETED !");
        }
        else if (size == 1){
            head=tail=null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
        size--;
    }
    void deleteAtTail(){
        if (head == null){
            System.out.println("TAIL CANT BE DELETED !");
        }
        else if (size == 1){
            head=tail=null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp=temp.next;
        }
    }
    void displayReverse(){
        Node temp = tail;
        while(temp !=null){
        System.out.print(temp.val + " ");
        temp = temp.prev;
        }
    }
}


public class doublylinkedlistclass{
    public static void main(String [] args){
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtHead(10);
        list.insertAtHead(20);
        list.insertAtHead(30);
        list.insertAtHead(40);
        list.display();
        list.deleteAtHead();
        list.display();
        list.deleteAtTail();
        list.display();
    }
}