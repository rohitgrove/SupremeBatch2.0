import java.util.Stack;

public class MiddleElementOfStack {
    public static void getMiddle(Stack<Integer> st, int midIdx) {
        if (midIdx == 1) {
            System.out.println(st.peek());
            return;
        }

        int ele = st.pop();
        getMiddle(st, midIdx - 1);
        st.push(ele);
    }

    public static void getMid(Stack<Integer> st) {
        int midIdx;
        if ((st.size() % 2) == 0) {
            midIdx = st.size() / 2;
        } else {
            midIdx = (st.size() / 2) + 1;
        }

        getMiddle(st, midIdx);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(33);
        st.push(37);
        st.push(25);
        st.push(47);
        st.push(43);
        getMid(st);
    }
}
