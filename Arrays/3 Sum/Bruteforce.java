
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Bruteforce 
//Generate all triplets which gives the sum zero and store it into list. 
//Then eliminate duplicate triplets by initially sorting and then eliminating the duplicates

class Bruteforce{
    
    static List<List<Integer>> three_Sum(int arr[]){
        int n = arr.length;
        //Creating Set of lists
        Set<List<Integer>> st = new HashSet<>();

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if((arr[i] + arr[j] + arr[k]) == 0) {

                        //Storing elements with sum zero into the list
                        List<Integer> temp = Arrays.asList(arr[i],arr[j],arr[k]);

                        //Sorting the elements
                        temp.sort(null);

                        //Storing the sorted eliminates into the set to eliminate the duplicates
                        st.add(temp);
                    }
                }
            }
        }

        //Returning the elements in the form of list of lists.
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {2,-2,0,3,-3,5};
        List<List<Integer>> ans = three_Sum(arr);
        System.out.println(ans);  
    }
}