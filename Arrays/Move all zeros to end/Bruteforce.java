
import java.util.ArrayList;
import java.util.Scanner;

//Move all zeros to end
//Bruteforce Approach
//Step1:Move all non-zero elements to the temp array or temp arraylist
//Step2:Restore all non-zero elements  to original array
//Refill remaining places with zeros
class Bruteforce{
    static void zeros_to_end(int arr[],int n){
        //Step-1
        ArrayList<Integer> temp = new ArrayList<>();
        for(int i=0;i<n;i++){
            if (arr[i] != 0) {
                temp.add(arr[i]);
            }
        }

        //Step-2
        for(int i=0;i<temp.size();i++){
            arr[i] =  temp.get(i);
        }

        //Step-3
        for(int i=temp.size();i<n;i++){
            arr[i] = 0;
        }

        //Printing output array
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
        zeros_to_end(arr,n);
    }
}