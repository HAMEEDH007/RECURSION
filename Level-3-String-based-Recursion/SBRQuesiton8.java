

public class SBRQuesiton8 {
    static void reverseString(String str, int index) {

        // Base condition
        if (index < 0) {
            return;
        }

        // Print current character
        System.out.print(str.charAt(index));

        // Recursive call
        reverseString(str, index - 1);
    }

    public static void main(String[] args) {

        String str = "HELLO";

        reverseString(str, str.length() - 1);
    }
}
