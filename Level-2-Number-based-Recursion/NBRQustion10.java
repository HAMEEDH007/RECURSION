// Find the nCr combination formula recursively using Pascal's relations. 

public class NBRQustion10 {
    public static void main(String[] args) {
        Combination combination = new Combination();

        int result = combination.calculate(5,2);

        System.out.println(result);
    }
}

class Combination {
    public int calculate(int n ,int r){
        if(r == 0 || n == r){
            return 1;
        }
        return calculate(n-1,r-1) + calculate(n -1, r);
    }
}