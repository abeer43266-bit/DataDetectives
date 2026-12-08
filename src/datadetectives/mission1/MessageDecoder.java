package datadetectives.mission1;

public class MessageDecoder {

    public static void process(String[] msgs, int shift) {

        for (int i = 0; i < msgs.length; i++) {

            String decoded = Cryptography.decrypt(msgs[i], shift);

            System.out.println("Message: " + decoded);
            System.out.println("Word count: " + MessageAnalyzer.countWords(decoded));
            System.out.println("Longest word: " + MessageAnalyzer.longestWord(decoded));
            System.out.println("Palindrome: " + MessageAnalyzer.isPalindrome(decoded));

            String codeWord = MessageAnalyzer.findCodeWord(decoded);

            if (!codeWord.equals("")) {
                System.out.println("CLUE 1 = " + codeWord);
            }

            System.out.println();
        }
    }
}
