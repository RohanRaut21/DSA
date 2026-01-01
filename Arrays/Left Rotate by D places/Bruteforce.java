import java.util.Scanner;

//In Bruteforce approach 
//Create temp array and copy first d element in temp array
//Then shift remaining elemets by d places leftwards
//Restore temp array in last d places in original array
class Bruteforce{

    static void left_Rotate_by_D(int arr[],int n,int d){
        d %= n;
        int temp[] = new int[d];

        //Coping d elements in temp array
        for(int i=0;i<d;i++){
            temp[i] = arr[i];
        }

        //Shifting array by d places leftward
        for(int i=d;i<n;i++){
            arr[i-d] = arr[i];
        }

        //Restoring temp in original array
        for(int i=n-d;i<n;i++){
            arr[i] = temp[i-(n-d)];
        }

        //Printing left shifted array
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter number of time to rotate array leftside");
        int  d = sc.nextInt();
        left_Rotate_by_D(arr,n,d);
        sc.close();
        
    }
}