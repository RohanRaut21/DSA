
import java.util.*;

//The minimum distance between the cows should be maximum
//Iterate through each possible distance and check if it is possible 
//If not return the previous distance
class Bruteforce{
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
        int n = arr.length;
        Arrays.sort(arr);
        int min = arr[0];
        int max = arr[n-1];
        for (int i = 1; i < max - min; i++) {
            if (canPossible(arr,i,cows) == true) {
            }
            else{
                return i-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {0,3,4,7,10,9};
        int cows = 4;
        int ans = minDistIsMax(arr, cows);
        System.out.println(ans);
    }
}