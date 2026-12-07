package datadetectives.mission1;

public class Cryptography {

    public static String toBinary(int n, int width) {
        String binary = "";
        if (n == 0) {
            binary = "0";
        }
        while (n > 0) {
            int remainder = n % 2;
            binary = remainder + binary;
            n = n / 2;
        }
        while (binary.length() < width) {
            binary = "0" + binary;
        }
        return binary;
    }

    public static String toHex(int n) {
        String hex = "";
        char[] digits = {'A', 'B', 'C', 'D', 'E', 'F'};
        if (n == 0) {
            return "0";
        }
        while (n > 0) {
            int remainder = n % 16;
            if (remainder < 10) {
                hex = String.valueOf(remainder) + hex;
            } else {
                hex = digits[remainder - 10] + hex;
            }
            n = n / 16;
        }
        return hex;
    }

    public static int binaryToInt(String s) {
        int decimal = 0;
        for (int i = 0; i < s.length(); i++) {
            char bit = s.charAt(i);
            int digit = bit - '0';
            int power = s.length() - 1 - i;
            decimal += digit * (int) Math.pow(2, power);
        }
        return decimal;
    }

    public static String decrypt(String message, int shift) {
        String decrypted = "";
        for (int i = 0; i < message.length(); i++) {
            char ch = message.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                char base = 'a';
                if (ch >= 'A' && ch <= 'Z') {
                    base = 'A';
                }
                int position = ch - base;
                int newPosition = (position - shift + 26) % 26;
                char newChar = (char) (base + newPosition);
                decrypted += newChar;
            } else {
                decrypted += ch;
            }
        }
        return decrypted;
    }

}
