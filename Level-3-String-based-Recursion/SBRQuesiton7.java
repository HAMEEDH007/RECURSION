
// Print all characters of a string one by one recursively.
public class SBRQuesiton7 {
        static void printCharacters(String str, int index) {

        // Base condition
        if (index == str.length()) {
            return;
        }

        // Print current character
        System.out.println(str.charAt(index));

        // Recursive call
        printCharacters(str, index + 1);
    }
    public static void main(String[] args) {
        String str = "HELLO";

        printCharacters(str, 0);
    }
}
