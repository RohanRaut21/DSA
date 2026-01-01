public class Better {
    static boolean binary_Search(int[] arr, int target){
        int n = arr.length;
        int low = 0; 
        int high = n - 1;
        while (low <= high) {
            int mid = (low + high)/2;
            if(arr[mid] == target){
                return true;
            }
            else if (arr[mid] <= target) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return false;
    }
    static boolean isTargestExist(int[][] arr, int target){
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0;i<n;i++){
            if(arr[i][0] <= target && target <= arr[i][m-1]){
                return binary_Search(arr[i], target);
            } 
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arr = {{3,4,7,9},{12,13,16,18},{20,21,23,29}};
        int target = 23;
        boolean ans = isTargestExist(arr, target);
        System.out.println(ans);
    }
}
