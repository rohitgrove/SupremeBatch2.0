public class MergeNodesInBetweenZeros {
    public static Node mergeNodes(Node head) {
        Node newHead = new Node(-1);
        Node it = newHead;

        int sum = 0;
        Node it2 = head.next;

        while (it2 != null) {
            if (it2.data != 0) {
                sum += it2.data;
            } else {
                Node newNode = new Node(sum);
                it.next = newNode;
                it = it.next;
                sum = 0;
            }
            it2 = it2.next;
        }

        return newHead.next;
    }

    public static void main(String[] args) {
        LinkedList ll1 = new LinkedList();
        ll1.insertAtHead(0);
        ll1.insertAtTail(3);
        ll1.insertAtTail(1);
        ll1.insertAtTail(0);
        ll1.insertAtTail(4);
        ll1.insertAtTail(5);
        ll1.insertAtTail(2);
        ll1.insertAtTail(0);
        ll1.printLL();
        ll1.printLL(mergeNodes(ll1.head));

        LinkedList ll2 = new LinkedList();
        ll2.insertAtHead(0);
        ll2.insertAtTail(1);
        ll2.insertAtTail(0);
        ll2.insertAtTail(3);
        ll2.insertAtTail(0);
        ll2.insertAtTail(2);
        ll2.insertAtTail(2);
        ll2.insertAtTail(0);
        ll2.printLL();
        ll2.printLL(mergeNodes(ll2.head));
    }
}
