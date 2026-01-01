//Optimal Approach to find union of two arrays
//Step1: Declare an ArrayList union to store union of an arrray
//Set two pointer i and j on two array for comparing the elements with each other to find which should to store first in arraylist
//If ArrayList is empty or previous element is not identical then new element is added to the ArrayList
//Again two while loops are run to add remaining elements in either of the array
import java.util.ArrayList;
class optimal{    
    static ArrayList<Integer> findUnion(int arr1[], int arr2[], int n, int m){
        int i = 0; 
        int j = 0;
        ArrayList<Integer> union = new ArrayList<>();
        
        while(i<n && j<m){
            if(arr1[i]<=arr2[j]){
                if((union.isEmpty()) || (union.get(union.size() - 1)) != arr1[i]){
                    union.add(arr1[i]);
                }
                i++;
            }
            else{
                if(union.isEmpty()|| (union.get(union.size()-1)) != arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
            }
        }
        while(i<n){
            if((union.isEmpty()) || (union.get(union.size() - 1)) != arr1[i]){
                    union.add(arr1[i]);
                }
                i++;
        }    
        while(j<m){
            if(union.isEmpty() || (union.get(union.size()-1)) != arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
        }
        return union;
    }
    public static void main(String[]args){
        int arr1[] = {1,2,4,6,7,9,10,11,12};
        int arr2[] = {2,3,4,5,9,10};
        int n = arr1.length;
        int m = arr2.length;
        ArrayList<Integer> union= findUnion(arr1,arr2,n,m);
        
        for(int num : union){
            System.out.print(" "+num);
        } 
    }
}