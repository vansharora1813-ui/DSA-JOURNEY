lass Solution {
    Node deleteNode(Node head, int key) {

        if (head == null) return null;

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = null;

        if (head.data == key) {
            head = head.next;
            temp.next = head;
            return head;
        }

        Node temporary = head;

        while (temporary.next != null) {
            if (temporary.next.data == key) {

                // Update tail if it is being deleted
                if (temporary.next == temp) {
                    temp = temporary;
                }

                temporary.next = temporary.next.next;
                break;
            }

            temporary = temporary.next;
        }

        temp.next = head;
        return head;
    }
}