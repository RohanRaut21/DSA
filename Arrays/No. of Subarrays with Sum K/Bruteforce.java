class Bruteforce{
    static int no_Of_Subarray_With_Sum_K(int arr[],int K){
        int cnt = 0;
        int n = arr.length;

        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum += arr[j];
                if(sum == K)cnt++;
            }
            
        }
        return cnt;
    }
    public static void main(String[] args) {
        int K = 3;
        int arr[] = {1,2,3,-3,1,1,1,4,2,-3};
        int num = no_Of_Subarray_With_Sum_K(arr,K);
        System.out.println(num);
    }
}