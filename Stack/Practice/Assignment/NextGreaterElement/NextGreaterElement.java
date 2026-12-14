import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NextGreaterElement {
    public static int[] nextLargerNodes(ListNode head) {
        List<Integer> ll = new ArrayList<>();
        ListNode temp = head;
        while (temp != null) {
            ll.add(temp.val);
            temp = temp.next;
        }

        Stack<Integer> st = new Stack<>();
        int ans[] = new int[ll.size()];

        for (int i = 0; i < ll.size(); i++) {
            while (!st.isEmpty() && ll.get(i) > ll.get(st.peek())) {
                int kids = st.pop();
                ans[kids] = ll.get(i);
            }
            st.push(i);
        }

        return ans;
    }

    public static void printArr(int arr[]) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(1);
        ListNode node3 = new ListNode(5);

        ListNode head = node1;
        node1.next = node2;
        node2.next = node3;
        printArr(nextLargerNodes(head));
    }
}
