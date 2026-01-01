public class Recursive {
    
    static int binary_Search(int arr[],int low,int high,int target){
        if (low > high) {
            return -1;
        }
        int mid = (low + high)/2;

        if (arr[mid] == target) {
            return mid;
        }
        else if (arr[mid] < target) {
            return binary_Search(arr, mid+1 , high, target);
        }   
        return binary_Search(arr, low, mid - 1, target);
    }
    public static void main(String[] args) {
        int arr[] = {3,4,6,7,9,12,16,17};
        int target = 6;
        int ans = binary_Search(arr, 0, arr.length -1, target);
        System.out.println(ans);
    }
}
 