import java.util.Stack;

public class MinimumBracketReversal {
    public static int countMinReversals(String s) {
        if (s.length() % 2 != 0) {
            return -1;
        }

        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '{') {
                st.push(ch);
            } else {
                if (!st.isEmpty() && st.peek() == '{') {
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }

        int ans = 0;
        while (!st.isEmpty()) {
            char a = st.pop();
            char b = st.pop();
            if (a == b) {
                ans += 1;
            } else {
                ans += 2;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println(countMinReversals("}{{}}{{{"));
        System.out.println(countMinReversals("{{}{{{}{{}}{{"));
    }
}
