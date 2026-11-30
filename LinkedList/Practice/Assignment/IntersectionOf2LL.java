public class IntersectionOf2LL {
    public static int size(Node head) {
        Node temp = head;
        int size = 0;
        while (temp.next != null) {
            size++;
            temp = temp.next;
        }
        return size;
    }

    public static Node getIntersectionNode(Node headA, Node headB) {
        Node tempA = headA;
        Node tempB = headB;

        while (tempA.next != null && tempB.next != null) {
            if (tempA == tempB) {
                return tempA;
            }

            tempA = tempA.next;
            tempB = tempB.next;
        }

        if (tempA.next == null && tempB.next == null && tempA != tempB) {
            return null;
        }

        if (tempA.next == null) {
            int sizeB = size(tempB);
            while (sizeB-- > 0) {
                headB = headB.next;
            }
        } else {
            int sizeA = size(tempA);
            while (sizeA-- > 0) {
                headA = headA.next;
            }
        }

        while (headA != headB) {
            headA = headA.next;
            headB = headB.next;
        }

        return headA;
    }

    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    public static void main(String[] args) {
        Node node1 = new Node(4);
        Node node2 = new Node(1);
        Node node3 = new Node(8);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        Node node6 = new Node(5);
        Node node7 = new Node(6);
        Node node8 = new Node(1);

        Node head1 = node1;
        Node head2 = node6;

        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;

        node6.next = node7;
        node7.next = node8;
        node8.next = node3;
        printLL(head1);
        printLL(head2);

        System.out.println(getIntersectionNode(head1, head2).data);
    }
}
