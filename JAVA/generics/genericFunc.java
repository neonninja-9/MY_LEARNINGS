package generics;

public class genericFunc {
    public static <T> T add(T a, T b){
        return a + b;
    }
    public static void main(String[] args) {
     System.out.println(add(8, 8));
    }
}
