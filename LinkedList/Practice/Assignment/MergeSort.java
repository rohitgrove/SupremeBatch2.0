public class MergeSort {
    public static Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = getMid(head);
        Node left = head;
        Node right = mid.next;
        mid.next = null;

        left = mergeSort(left);
        right = mergeSort(right);
        return mergeTwoLists(left, right);
    }

    public static Node mergeTwoLists(Node list1, Node list2) {
        if (list1 == null) {
            return list1;
        }

        if (list2 == null) {
            return list2;
        }
        Node ans = new Node(-1);
        Node it = ans;
        Node head1 = list1;
        Node head2 = list2;

        while (head1 != null && head2 != null) {
            if (head1.data < head2.data) {
                it.next = head1;
                head1 = head1.next;
                it = it.next;
            } else {
                it.next = head2;
                head2 = head2.next;
                it = it.next;
            }
        }

        if (head1 != null) {
            it.next = head1;
        }

        if (head2 != null) {
            it.next = head2;
        }

        return ans.next;
    }
    
    public static Node sortList(Node head) {
        return mergeSort(head);
    }

    public static void main(String[] args) {
        LinkedList ll1 = new LinkedList();
        ll1.insertAtPosition(4, 1);
        ll1.insertAtPosition(2, 2);
        ll1.insertAtPosition(1, 3);
        ll1.insertAtPosition(3, 4);
        System.out.println("List1");
        ll1.printLL();
        ll1.printLL(sortList(ll1.head));

        LinkedList ll2 = new LinkedList();
        ll2.insertAtPosition(-1, 1);
        ll2.insertAtPosition(5, 2);
        ll2.insertAtPosition(3, 3);
        ll2.insertAtPosition(4, 4);
        ll2.insertAtPosition(0, 5);
        System.out.println("List2");
        ll2.printLL();
        ll2.printLL(sortList(ll2.head));
    }
}
