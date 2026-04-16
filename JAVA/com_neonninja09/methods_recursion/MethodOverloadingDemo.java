package methods_recursion;

public class MethodOverloadingDemo {
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Integer sum: " + add(10, 20));
        System.out.println("Double sum: " + add(5.5, 3.2));
    }
}
