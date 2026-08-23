public class sorting {
    public static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void bubbleSort(int[] arr) {
        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j + 1] < arr[j]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (swapped == false)
                break;
        }

    }

    public static void insertionSort(int[] arr) {// O(n^2)
        // assume that the arr is divided into two parts one is sorted and other is
        // unsorted, the initial size of sorted array is one because the single elements
        // is always sorted
        int i;
        int j;
        int key;
        for (i = 1; i < arr.length; i++) {
            key = arr[i];// pick the first element of unsorted part
            j = i - 1;// decide the right bound of sorted part
            while (j >= 0 && arr[j] > key) {// shift greater elements than key to right
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void mergeSort(int[] arr) {
        mergeHelper(arr, 0, arr.length - 1);
    }

    public static void mergeHelper(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;
        mergeHelper(arr, low, mid);
        mergeHelper(arr, mid + 1, high);
        merge(arr, low, mid, high);
    }

    public static void merge(int[] arr, int low, int mid, int high) {
        int[] merged = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int index = 0;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                merged[index++] = arr[left++];
            } else {
                merged[index++] = arr[right++];
            }
        }

        while (left <= mid) {
            merged[index++] = arr[left++];
        }

        while (right <= high) {
            merged[index++] = arr[right++];
        }

        for (int offset = 0; offset < merged.length; offset++) {
            arr[low + offset] = merged[offset];
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        int j = low;
        while(j< high){
            if(arr[j]<=pivot){
                swap(arr, ++i, j);
            }
            j++;
        }
        swap(arr, ++i, high);
        return i;//pivot index
    }

    public static void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);//pi is the index of pivot
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }

    }

    public static void quickSort(int[] arr) {
        quickSortHelper(arr, 0, arr.length - 1);

    }

    public static void main(String[] args) {
        int[] arr = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        quickSort(arr);
        for (int num : arr) {
            System.out.println(num);
        }

    }
}
