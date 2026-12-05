
// Remove all occurences of a character from a string recursively.
public class SBRQuesiton6 {
    static String removeChar(String str,char ch){
        if(str.length() == 0){
            return "";
        }

        String smallAns = removeChar(str.substring(1), ch);

        if(str.charAt(0) == ch){
            return smallAns;
        }

        return str.charAt(0) + smallAns;
    }
    public static void main(String[] args) {
        String str = "Banana";
        char ch = 'a';

        System.out.println(removeChar(str, ch));
    }
}
