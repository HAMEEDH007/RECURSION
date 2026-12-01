// Check if a string is palindrome using recursion.

public class SBRQuesiton2 {
    public static void main(String[] args) {
        String palcheck = "MADAM";
        Reverse rev = new Reverse();
        PalindromeCheck pal = new PalindromeCheck();
        String reverse = rev.reverse(palcheck);
        boolean palindrome = pal.palindrome(palcheck,reverse);
        System.out.println(palindrome);

    }
}
class Reverse{
    public String reverse(String str){
        if(str.isEmpty()){
            return "";
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }
}
class PalindromeCheck{
    public boolean palindrome(String str,String str2){
        return str.equals(str2);
    }
}