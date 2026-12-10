package datadetectives.mission1;

public class MessageAnalyzer {

    public static int countWords(String msg) {
        int count = 0;
        for (int i = 0; i < msg.length(); i++) {
            if (msg.charAt(i) != ' ' && (i == 0 || msg.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        return count;
    }

    public static String longestWord(String msg) {
        String longest = "";
        String word = "";

        for (int i = 0; i < msg.length(); i++) {
            char ch = msg.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else {
                if (word.length() > longest.length()) {
                    longest = word;
                }
                word = "";
            }
        }

        if (word.length() > longest.length()) {
            longest = word;
        }

        return longest;
    }

    public static boolean isPalindrome(String msg) {
        int left = 0;
        int right = msg.length() - 1;

        while (left < right) {
            if (msg.charAt(left) == ' ') {
                left++;
            } else if (msg.charAt(right) == ' ') {
                right--;
            } else {
                if (msg.charAt(left) != msg.charAt(right)) {
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }

    public static String findCodeWord(String msg) {
        String word = "";
        boolean key = false;

        for (int i = 0; i < msg.length(); i++) {
            char ch = msg.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else {
                if (word.length() > 0) {
                    if (key) {
                        return word.toUpperCase();
                    }

                    if (word.equalsIgnoreCase("key")) {
                        key = true;
                    }

                    word = "";
                }
            }
        }

        if (word.length() > 0 && key) {
            return word.toUpperCase();
        }

        return "";
    }
}
