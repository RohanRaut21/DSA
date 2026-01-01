//Return index of peak element in an array
import java.util.Scanner;

class Bruteforce{
    
    static int findPeakElement(int[] nums) {
        int n = nums.length;

        for(int i=0;i<n;i++){
            if((i==0 || nums[i-1] < nums[i]) && (i==n-1 || nums[i] > nums[i+1])){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = findPeakElement(arr);
        System.out.println(ans);
        sc.close();
    }
}