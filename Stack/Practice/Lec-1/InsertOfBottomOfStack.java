import java.util.Stack;

public class InsertOfBottomOfStack {
    public static void insertAtBottom(Stack<Integer> st, int data) {
        if (st.isEmpty()) {
            st.push(data);
            return;
        }

        int ele = st.pop();
        insertAtBottom(st, data);
        st.push(ele);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st);
        insertAtBottom(st, 400);
        System.out.println(st);
    }
}
