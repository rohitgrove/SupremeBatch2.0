import java.util.Stack;

public class ReverseAStack {
    public static void insertAtBottom(Stack<Integer> st, int data) {
        if (st.isEmpty()) {
            st.push(data);
            return;
        }

        int ele = st.pop();
        insertAtBottom(st, data);
        st.push(ele);
    }

    public static void reverse(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        int ele = st.pop();
        reverse(st);
        insertAtBottom(st, ele);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
    }
}
