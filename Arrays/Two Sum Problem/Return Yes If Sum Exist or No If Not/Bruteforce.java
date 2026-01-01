//Bruteforce-Approach
//Iterate through the array and is sum of two elements is equal to target
//Time Complexity--O(N^2)
//Space Complexity--O(1)
import java.util.Scanner;

class Bruteforce{
    static String twoSum(int arr[],int target){
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if (arr[i] + arr[j] ==target) {
                    return "Yes";
                }
            }
        }
        return "No";
    }
    public static void main(String[]args){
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