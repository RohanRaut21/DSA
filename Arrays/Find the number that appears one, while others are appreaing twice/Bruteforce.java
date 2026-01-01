// Bruteforce Approach- Using linear search
// Iterate through an array and increment count for each number appreaing in an array
// Find if any number has count = 1 return that number
import java.util.Scanner;
public class Bruteforce {
    static int single_Num(int arr[],int n){
        
        for(int i=0;i<n;i++){
            int count = 0;
            int num = arr[i];
            for(int j=0;j<n;j++){
                if (arr[j] == num) {
                    count++;
                }
            }
            if(count==1){
                    return num;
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
        int ans = single_Num(arr,n);
        System.out.println(ans);
    }
}
