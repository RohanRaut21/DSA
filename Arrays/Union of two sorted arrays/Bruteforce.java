
import java.util.Set;
import java.util.TreeSet;

//Bruteforce Approach--
//Use TreeSet collection framework in java stores unique elements in sorted manner
//Add arr1 and arr2 to (union) TreeSet
 
public class Bruteforce {

    static void findUnion(int arr1[],int n,int arr2[],int m)    {
        Set<Integer> union = new TreeSet<>();

        //Adding unique elements in arr1 to union
        for(int i=0;i<n;i++){
            union.add(arr1[i]);
        }
         //Adding unique elements in arr2 to union which in not in arr1
        for(int i=0;i<m;i++){
            union.add(arr2[i]);
        }
        //Printing the output
        
        for(int num:union){
            System.out.print(num+" ");
        }
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,4,6,7,9,10};
        int arr2[] = {2,3,4,5,9,10};
        int n = arr1.length;
        int m = arr2.length;
        findUnion(arr1,n,arr2,m);
    }
}
