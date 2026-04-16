package pkg_logic;

public class even_odd {

    public static String evenOdd(int n ){
        return n%2==0?"even":"odd";
    }
    public static String evenOddbybit(int n){
        return (n & 1) == 0 ? "even" : "odd";
    }

    public static void main(String[] args) {
        int[] nums = {4,32,65,4,6,7,8,6,54,3};
        for(int num:nums){
            System.out.println(num + ": " + evenOdd(num));
        }
    }
    
}
