package pkg_logic;

public class sumOfSquars {
    public static int squarSum (int n){
        return (n * (n + 1) * 
               (2 * n + 1)) / 6;
    }
    public static void main(String[] args) {

        int n = 10;
        System.out.println(squarSum(n));
    }
    
}
