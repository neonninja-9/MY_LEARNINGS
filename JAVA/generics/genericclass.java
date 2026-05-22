package generics;

public class genericclass {
    private static class Calculator<T extends Number> {
        T add(T a ,T b ){
            return a;
        }
    }
    public static void main(String[] args) {
        System.out.println(new Calculator<Integer>().add(4,6));
    }

}
