public class OddEvenLinkedList {
    public static Node oddEvenList(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node h1 = head;
        Node h2 = head.next;
        Node evenHead = head.next;

        while (h2 != null && h2.next != null) {
            h1.next = h2.next;
            h2.next = h2.next.next;

            h1 = h1.next;
            h2 = h2.next;
        }
        h1.next = evenHead;
        return head;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtHead(1);
        ll.insertAtTail(2);
        ll.insertAtTail(3);
        ll.insertAtTail(4);
        ll.insertAtTail(5);
        ll.printLL();
        ll.printLL(oddEvenList(ll.head));
    }
}
