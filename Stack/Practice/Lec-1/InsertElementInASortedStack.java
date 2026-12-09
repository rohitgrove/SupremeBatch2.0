import java.util.Stack;

public class InsertElementInASortedStack {
    public static void insertAtSortedSt(Stack<Integer> st, int data) {
        if (st.isEmpty() || data > st.peek()) {
            st.push(data);
            return;
        }

        int ele = st.pop();
        insertAtSortedSt(st, data);
        st.push(ele);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        insertAtSortedSt(st, 25);
        System.out.println(st);
    }
}
