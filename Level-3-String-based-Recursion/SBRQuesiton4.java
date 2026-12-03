// Remove all spaces from a string recursively

public class SBRQuesiton4 {
    public static void main(String[] args) {
        String str = "Java is easy to learn";

        String result = removeSpace(str , 0);
        System.out.println(result);

        
    }
    public static String removeSpace(String str , int index){
            if(index == str.length()){
                return "";
            }
            char ch = str.charAt(index);

            String remaining = removeSpace(str,index + 1);

            if(ch == ' '){
                return remaining;
            }
            return ch + remaining;
        }
}
