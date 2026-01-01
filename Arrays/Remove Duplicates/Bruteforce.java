//Remove Duplicates 
//Bruteforce-Use Set data Structure

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class Bruteforce{

    static void remove_Duplicates(int arr[],int n){
        Set<Integer> temp = new HashSet<Integer>();
        for(int i=0;i<n;i++){
        temp.add(arr[i]);
        }
        for(int num:temp){
            System.out.print(num+" ");
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        remove_Duplicates(arr, n);
        
    }
}