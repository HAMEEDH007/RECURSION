// 1.Reverse a String using recursion

public class SBRQuesiton1 {
    public static void main(String[] args) {
        String str = "HELLO";
        Reverse obj = new Reverse();
        String result = obj.reverse(str);
        System.out.println(result);
    }
}

class Reverse {
    public String reverse(String str){
        if(str.isEmpty()){
            return "";
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }
}