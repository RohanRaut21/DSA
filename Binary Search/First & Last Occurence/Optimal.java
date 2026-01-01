

public class Optimal {
    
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

    static int upper_Bound(int arr[],int x){
        int ans = arr.length;
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] > x) {
                ans = mid;
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }

    static int[] first_Last_Occurence(int arr[],int target){

        int ans[] = new int[2];
        int first = lower_Bound(arr, target);
        if (arr[first] != arr.length || arr[first] != target) {
            ans[0] = -1;
            ans[1] = -1;
            return ans;
        }
        ans[0] = first;
        ans[1] = upper_Bound(arr, target) - 1;  
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,8,8,11,13};
        int x = 8;

        int ans[] = first_Last_Occurence(arr, x);
        for(int num:ans){
            System.out.print(num+" ");
        }
    }
}
