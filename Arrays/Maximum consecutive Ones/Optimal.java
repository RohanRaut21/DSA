//Max = stores maximum value of count
//count = stores frequency of consecutive numbers
//Iterate through the array and if array element is 1 the incremet count variable else then count to zero
//Refer the maximum value of count for required solution
import java.util.Scanner;

class Optimal{
    static int Max_Consecutive_Ones(int arr[],int n){
        int count = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            if(arr[i] == 1){
                count = count +1;
                max = Math.max(count, max);
            }
            else{
                count = 0;
            }
        }
        return max;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int ans = Max_Consecutive_Ones(arr,n);
        System.out.println(ans);
    }
}