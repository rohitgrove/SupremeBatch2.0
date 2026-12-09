import java.util.Stack;

public class ReverseString {
    public static String revString(String str) {
        Stack<Character> st = new Stack<>();
        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            st.push(str.charAt(i));
        }

        while (!st.isEmpty()) {
            ans += st.pop();
        }

        return ans;
    }

    public static void reverseString(char[] s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length; i++) {
            st.push(s[i]);
        }

        int idx = 0;
        while (!st.isEmpty()) {
            s[idx] = st.pop();
            idx++;
        }
    }

    public static void print(char[] s) {
        for (char ch : s) {
            System.out.print(ch + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String str = "Rohit";
        System.out.println(revString(str));
        char[] s = { 'h', 'e', 'l', 'l', 'o' };
        print(s);
        reverseString(s);
        print(s);
    }
}
