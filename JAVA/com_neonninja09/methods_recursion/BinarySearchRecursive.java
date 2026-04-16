package methods_recursion;

public class BinarySearchRecursive {
    public static int binarySearch(int[] numbers, int target, int left, int right) {
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        if (numbers[mid] == target) {
            return mid;
        }

        if (numbers[mid] > target) {
            return binarySearch(numbers, target, left, mid - 1);
        }

        return binarySearch(numbers, target, mid + 1, right);
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 7, 10, 15, 19};
        int target = 10;

        System.out.println("Target index: " + binarySearch(numbers, target, 0, numbers.length - 1));
    }
}
