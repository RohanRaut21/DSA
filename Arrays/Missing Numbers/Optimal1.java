public class Optimal1 {
    static int findMissingNumber(int arr[],int N){
        int sum1 = (N*(N+1))/2;
        int sum2 = 0;
        for(int i=0;i<N-1;i++){
            sum2 += arr[i];
        }
        
        return sum1 -sum2;
    }
    public static void main(String[] args) {
        int N = 5;
        int arr[] = {1,2,4,5};
        int ans = findMissingNumber(arr,N);
        System.out.println(ans);
    }
}
