//Maximum subarray product
class Bruteforce{

    static int max_Subarray_Product(int arr[]){
        int n = arr.length;
        int max = -1;
        for(int i = 0;i<n;i++){
            int product = 1;
            for (int j = i; j < n; j++) {
                product *= arr[j];
                max = Math.max(max, product);
            }
        }
        return max;
    }
    public static void main(String[]args){
        int arr[] = {3,2,-2,4};
        int ans = max_Subarray_Product(arr);
        System.out.println(ans);
    }
}