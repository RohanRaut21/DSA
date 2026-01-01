class Last {
    static int last_Occurence(int arr[],int x){
        int last = -1;
        int n = arr.length;
        int low = 0;
        int high = n-1;

        while (low <= high) {
            int mid = (low + high)/2;

            if (arr[mid] == x) {
                last = mid;
                low = mid + 1;
            }
            else if (arr[mid] < x) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return last;
    }
    public static void main(String[] args) {
        int arr[] = {2,8,8,8,8,11,13};
        int x = 11;
        int ans = last_Occurence(arr, x);
        System.out.println(ans);
    }    
}
