package STACKS;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

class Stack {
    Node head;
    int length;

    int peek() {
        if (head == null) return -1;
        return head.val;
    }

    int pop() {
        if (head == null) {
            System.out.println("ALREADY EMPTY");
            return -1;
        }

        int x = head.val;
        head = head.next;
        length--;
        return x;
    }

    void push(int val) {
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
        length++;
    }

    int size() {
        return length;
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}

public class stackusingll {
    public static void main(String[] args) {
        Stack st = new Stack();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        st.display();
        System.out.println(st.size());
    }
}