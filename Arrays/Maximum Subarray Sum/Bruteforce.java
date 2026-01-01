//Bruteforce Approach 
//Create and find sum for every possible subarray
//Consider the greatest subarray sum for max_sum 
//Time Complexity--O(N^3)
//Space Complexity--O(1)
class Bruteforce{
    static int maximumSubarraySum(int arr[]){
        int n = arr.length;
        int max_sum = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int sum = 0;
                for(int k=i;k<=j;k++){
                    sum +=arr[k];
                }
                max_sum = Math.max(max_sum, sum);
            }
        }
        return max_sum;
    }
    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3,8};
        int max_sum = maximumSubarraySum(arr);
        System.out.println(max_sum);
    }
}