import java.util.*;

public class array {
    public static void print(int[] arr) {// inheritly passed by referance
        for (int num : arr) {
            System.out.println(num);
        }
    }

    public static void plusOne(int[] arr) {
        arr = arr.clone();
        // or Arrays.copyOf()
        for (int i = 0; i < arr.length; i++) {// .size() will not work
            arr[i]++;
        }
    }

    public static void allPairs(int[] arr) {
        int i = 0;
        int j = i;
        while (i < arr.length) {
            while (j < arr.length) {
                System.out.print("(" + arr[i] + "," + arr[j] + "),");
                j++;
            }
            i++;
        }

    }

    public static void main(String[] args) {
        int[] arr = new int[10];// initilization
        Arrays.setAll(arr, i -> arr[i]+1);
        // Scanner scn = new Scanner(System.in);
        // bulk input
        // for (int i = 0; i < 5; i++) {
        // arr[i] = scn.nextInt();
        // }
        // scn.close();// close the scanner
        // bulk printing
        // plusOne(arr);
        // print(arr);
        // System.out.println(arr.toString());
        allPairs(arr);







    }
}