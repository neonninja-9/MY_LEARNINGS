package logic_buliding_java;
public class prime {
    public static void getPrime(int n){
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        int n = 19;
        getPrime(n);
    }
    
}
