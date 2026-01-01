//Optimal Approach -- Using two pointer approach
//Sort the array
//Set left pointer to index 0 and right pointer to index n-1
//Iterate while left < right and chech if sum(arr[left] + arr[rigth]) equal to target is yes return "Yes"
//If sum <target then left++ else right++
//If not found return "No"

import java.util.Arrays;
import java.util.Scanner;

public class Optimal {
    static String twoSum(int arr[],int target){
        int n = arr.length;
        Arrays.sort(arr);
        int left = 0;
        int right = n-1;
        while(left<right){
            int sum = arr[left] +arr[right];
            if ( sum == target) {
                return "Yes";
            }
            else if (sum > target) {
                right--;
            }
            else{
                left++;
            }         
        }
        return "No";
    }
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        String ans = twoSum(arr,target);
        System.out.println(ans);    
    }
}
