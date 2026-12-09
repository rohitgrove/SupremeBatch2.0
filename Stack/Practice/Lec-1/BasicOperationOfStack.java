import java.util.Stack;

public class BasicOperationOfStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);

        System.out.println("Size Of Stack: " + st.size());
        st.pop();

        if (st.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack is not empty");
        }

        System.out.println("Top element: " + st.peek());
    }
}
