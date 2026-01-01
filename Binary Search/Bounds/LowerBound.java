class LowerBound{

    static int lower_Bound(int arr[],int x){
        int ans = arr.length;
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] >= x) {
                ans = mid;
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[]args){
        int arr[] = {1,2,3,3,7,8,9,9,9,11};
        int x = 10;
        int ans = lower_Bound(arr, x);
        System.out.println(ans);
    }
}