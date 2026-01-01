import java.util.*;
public class Optimal {
    static boolean canPossible(int[] arr, int distance, int cows){
        int n = arr.length;
        int cntCows = 1;
        int lastCow = arr[0];
        for (int i = 1; i < n; i++) {
            if ((arr[i] - lastCow) >= distance) {
                cntCows += 1;
                lastCow= arr[i];
            }
        }
        return cntCows >= cows;
    }
    static int minDistIsMax(int[] arr, int cows){
        Arrays.sort(arr);
        int n = arr.length;
        int low = 1;
        int high = arr[n-1] - arr[0];
        while (low <= high) {
            int mid = (low + high)/2;
            if (canPossible(arr, mid, cows) == true) {
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return high; 
    }
    public static void main(String[] args) {
        int arr[] = {0,3,4,7,10,9};
        int cows = 4;
        int ans = minDistIsMax(arr, cows);
        System.out.println(ans);
    }
}
