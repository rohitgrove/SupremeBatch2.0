public class ShortestCompletingWord {
    public static boolean dominates(int[] count1, int count2[]) {
        for (int i = 0; i < 26; i++) {
            if (count1[i] < count2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] countLetters(String word) {
        int freq[] = new int[26];
        
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (Character.isAlphabetic(ch)) {
                freq[Character.toLowerCase(ch) - 'a']++;
            }
        }

        return freq;
    }

    public static String shortestCompletingWord(String licensePlate, String[] words) {
        int target[] = countLetters(licensePlate);
        String ans = "";

        for (String word : words) {
            if ((ans.isEmpty() || word.length() < ans.length()) && dominates(countLetters(word), target)) {
                ans = word;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String licensePlate1 = "1s3 PSt";
        String[] words1 = { "step", "steps", "stripe", "stepple" };
        System.out.println(shortestCompletingWord(licensePlate1, words1));
        String licensePlate2 = "1s3 456";
        String[] words2 = { "looks", "pest", "stew", "show" };
        System.out.println(shortestCompletingWord(licensePlate2, words2));
    }
}
