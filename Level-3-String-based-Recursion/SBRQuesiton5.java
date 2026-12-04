
// Replace all occurences of a character(say 'a' --> 'x') recursively
public class SBRQuesiton5 {
    public static void main(String[] args) {
        String str = "banana";

        String result = replace(str, 0, 'a', 'x');

        System.out.println(result);
    }

    static String replace(String str, int index, char oldChar, char newChar) {

        // Base condition
        if (index == str.length()) {
            return "";
        }

        char ch = str.charAt(index);

        // Replace character if it matches
        if (ch == oldChar) {
            ch = newChar;
        }

        return ch + replace(str, index + 1, oldChar, newChar);
    }
}
