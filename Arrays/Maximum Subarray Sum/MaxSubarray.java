public class MaxSubarray{
    static void maximumSubarray(int arr[]){
        int n = arr.length;
        long max = Long.MIN_VALUE;
        int start = 0;
        int ansStart = 0;
        int ansEnd = 0;
        int sum = 0;
        for(int i=0;i<n;i++){
            if(sum==0)start=i;
            sum +=arr[i];
            if(sum>max) {
                max = sum;
                ansStart = start;
                ansEnd = i;
            }
            if(sum<0){
                sum = 0;
            }
        }
        for(int i= ansStart;i<=ansEnd;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        maximumSubarray(arr);
    }
}
