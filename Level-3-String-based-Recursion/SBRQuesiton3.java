// Count vowels in a string recursively.
public class SBRQuesiton3 {
    public static void main(String[] args) {
        String str = "programming";

        VowelCounter vc = new VowelCounter();
        int result = vc.count(str, 0);

        System.out.println("Vowel count: " + result);
    }
}

class VowelCounter {
    public int count(String str, int index) {

        // Base condition
        if (index == str.length()) {
            return 0;
        }

        char ch = Character.toLowerCase(str.charAt(index));

        // Check whether current character is a vowel
        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u') {

            return 1 + count(str, index + 1);
        }

        return count(str, index + 1);
    }
}