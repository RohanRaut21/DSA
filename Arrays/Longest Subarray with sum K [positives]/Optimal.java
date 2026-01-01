
public class Optimal {
    public static int getLongestSubarray(int []arr, long given_sum) {
        int n = arr.length; // size of the array.

        int left = 0, right = 0; // 2 pointers
        long sum = arr[0];
        int maxLen = 0;
        while (right < n) {
            // if sum > given_sum, reduce the subarray from left
            // until sum becomes less or equal to k:
            while (left <= right && sum > given_sum) {
                sum -= arr[left];
                left++;
            }

            // if sum = given_sum, update the maxLen i.e. answer:
            if (sum == given_sum) {
                maxLen = Math.max(maxLen, right - left + 1);
            }

            // Move forward thw right pointer:
            right++;
            if (right < n) sum += arr[right];
        }

        return maxLen;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 1, 9};
        long given_sum = 10;
        int len = getLongestSubarray(arr, given_sum);
        System.out.println("The length of the longest subarray is: " + len);
    }
}