package pkg_logic;

public class sumOfNatural {
    public static int naturalSum(int n){
        return (n * (n + 1)) / 2;
        
    }
    public static void main(String[] args) {
        System.out.println("sumof first 5 natural numbers is : " + naturalSum(5));
    }
}
