public class CheckIfWordIsValidAfterSubstitutions {
    public static boolean isValid(String s) {
        if (s.length() == 0) {
            return true;
        }

        int find = s.indexOf("abc");

        if (find != -1) {
            String t1 = s.substring(0, find);
            String t2 = s.substring(find + 3);
            return isValid(t1 + t2);
        }

        return false;
    }

    public static void main(String[] args) {
        String s1 = "aabcbc";
        System.out.println(isValid(s1));
        String s2 = "abcabcababcc";
        System.out.println(isValid(s2));
        String s3 = "abccba";
        System.out.println(isValid(s3));
    }
}
