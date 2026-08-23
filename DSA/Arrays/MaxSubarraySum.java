public class MaxSubarraySum {

    // naive approch
    public static int[][] getAllSubArray(int[] arr) {
        int totalSubarrays = (arr.length * (arr.length + 1)) / 2;// n*(n+1) / 2
        int[][] allSubArrays = new int[totalSubarrays][];// only initialize the outer array

        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int length = j - i + 1; // size of a subarray
                allSubArrays[index] = new int[length];// initialize the inner array with subarray length
                for (int k = 0; k < length; k++) {
                    allSubArrays[index][k] = arr[i + k];
                }
                index++;
            }
        }
        return allSubArrays;
    }

    static int sum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;

    }
    //brute Force O(n^3)
    public static int maxSubarraySum1(int[][] arr) {
        int maxSum = sum(arr[0]);
        for (int i = 0; i < arr.length; i++) {
            int currSum = sum(arr[i]);
            if (currSum > maxSum) {
                maxSum = currSum;
            }
        }
        return maxSum;
    }

    // most optimal approch: kadan's algo (if adding the current number making
    // current sum samaller to itself then don't add it instead start a new
    // currentSum) O(n)
    public static int maxSubarraySum2(int[] arr) {
        int maxSum = arr[0];
        int currSum = maxSum;
        for (int num : arr) {
            if (num == arr[0])
                continue;
            currSum = Math.max(num, currSum + num);
            maxSum = Math.max(currSum, maxSum);

        }

        return maxSum;
    }

    //using prefixSum O(n^2)
    public static int maxSubarraySum3(int[] arr) {
        int maxSum = Integer.MIN_VALUE;

        //calculate prefixSum
        int[] prefixSum = new int[arr.length];
        prefixSum[0] = arr[0];
        for(int i =1 ;i<arr.length;i++){
            prefixSum[i] = prefixSum[i-1] + arr[i];
        }
        int currSum = arr[0];
        //fint max subarray Sum
        for(int i = 0 ; i<arr.length;i++){
            for(int j =i;j<arr.length;j++){
                currSum = i==0?prefixSum[j] : prefixSum[j] - prefixSum[i-1];
                maxSum = Math.max(currSum , maxSum);
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, -5 };
        System.out.println(maxSubarraySum1(getAllSubArray(arr)));
        System.out.println(maxSubarraySum2(arr));
        System.out.println(maxSubarraySum3(arr));

    }

}
