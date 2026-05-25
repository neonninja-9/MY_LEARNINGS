package generics;

public class genericFunc {
    public static <T extends Number> double add(T a, T b){
        return a.doubleValue() + b.doubleValue();
    }
    public static void main(String[] args) {
     System.out.println(add(8, 8));
    }
}
