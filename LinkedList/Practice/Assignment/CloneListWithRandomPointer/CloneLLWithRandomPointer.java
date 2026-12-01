public class CloneLLWithRandomPointer {
    public static void printLL(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            if (temp.random != null) {
                System.out.print(" { " + temp.data + " Random: " + temp.random.data + " } -> ");
            } else {
                System.out.print(" { " + temp.data + " Random: Null  } -> ");
            }
            temp = temp.next;
        }
        System.out.println("Null");
    }

    public static ListNode copyRandomListHelperWithoutUsingHashMap(ListNode head) {
        if (head == null) {
            return head;
        }

        ListNode it = head;
        while (it != null) {
            ListNode cloneNode = new ListNode(it.data);
            cloneNode.next = it.next;
            it.next = cloneNode;
            it = it.next.next;
        }

        it = head;

        while (it != null) {
            ListNode nextNode = it.next;
            if (it.random != null) {
                nextNode.random = it.random.next;
            }
            it = it.next.next;
        }

        ListNode ans = head.next;
        ListNode mtpr = ans;
        it = head;

        while (it != null) {
            it.next = it.next.next;
            if (mtpr.next != null) {
                mtpr.next = mtpr.next.next;
                mtpr = mtpr.next;
            }
            it = it.next;
        }

        return ans;
    }

    public static ListNode copyRandomList(ListNode head) {
        return copyRandomListHelperWithoutUsingHashMap(head);
    }

    public static void main(String[] args) {
        ListNode first = new ListNode(7);
        ListNode second = new ListNode(13);
        ListNode third = new ListNode(11);
        ListNode fourth = new ListNode(10);
        ListNode fifth = new ListNode(1);
        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;
        second.random = first;
        third.random = fifth;
        fourth.random = third;
        fifth.random = first;
        ListNode head = first;
        printLL(head);
        // copyRandomList(head);
        printLL(copyRandomList(head));
    }
}
