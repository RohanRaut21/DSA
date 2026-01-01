import java.util.Scanner;

class Ascending{
    static boolean is_Sorted(int arr[],int n){
        for(int i=1;i<n;i++){
            if(arr[i]>=arr[i-1]){
            }
            else{
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        boolean sorted = is_Sorted(arr,n);
        System.out.println(sorted);
        sc.close();
    }
}