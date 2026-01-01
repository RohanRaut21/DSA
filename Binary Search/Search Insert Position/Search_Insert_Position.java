public class Search_Insert_Position {
    
    static int searchInsertPosition(int arr[],int x){
        int n = arr.length;
        int index = arr.length;
        int low = 0;
        int high = n-1;

        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] >=x) {
                index = mid;
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,4,7};
        int x = 4;
        int ans = searchInsertPosition(arr, x);
        System.out.println(ans);
    }
}
