//Optimal Approach(Kadane's Algorithm)
//Iterate through the array and add arr[i] to sum
//Consider the max as INT_MIN 
//If the sum exceed max the consider sum as new max
//If at any point sum become negative the drop that subarray
//Time Complexity--O(N)
//Space Complexity--O(1)
public class Optimal {
    static long maximumSubarraySum(int arr[]){
        int n = arr.length;
        long max = Long.MIN_VALUE;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum +=arr[i];
            if(sum>max) {
                max = sum;
            }
            if(sum<0){
                sum = 0;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        long max_sum = maximumSubarraySum(arr);
        System.out.println(max_sum);
    }
}
