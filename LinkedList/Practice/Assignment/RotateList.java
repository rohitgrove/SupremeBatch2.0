public class RotateList {
    public static int size(Node head) {
        Node temp = head;
        int size = 0;
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        return size;
    }

    public static Node rotateRight(Node head, int k) {
        if (head == null) {
            return head;
        }
        int len = size(head);
        int actualRotateK = (k % len);
        if (actualRotateK == 0) {
            return head;
        }

        Node temp = head;
        int lastKNodesPos = len - actualRotateK - 1;

        while (lastKNodesPos-- > 0) {
            temp = temp.next;
        }

        Node newHead = temp.next;
        temp.next = null;
        
        temp = newHead;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head;

        return newHead;
    }

    public static void main(String[] args) {
        LinkedList ll1 = new LinkedList();
        ll1.insertAtHead(1);
        ll1.insertAtTail(2);
        ll1.insertAtTail(3);
        ll1.insertAtTail(4);
        ll1.insertAtTail(5);
        ll1.printLL();
        ll1.printLL(rotateRight(ll1.head, 2));
        
        LinkedList ll2 = new LinkedList();
        ll2.insertAtHead(2);
        ll2.insertAtHead(1);
        ll2.insertAtHead(0);
        ll2.printLL();
        ll2.printLL(rotateRight(ll2.head, 4));
    }
}
