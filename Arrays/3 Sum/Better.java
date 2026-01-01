
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Better
public class Better {
    
    static List<List<Integer>> three_Sum(int arr[]){
        int n = arr.length;

        Set<List<Integer>> st = new HashSet<>();

        for(int i=0;i<n;i++){
            Set<Integer> hashset = new HashSet<>();
            for(int j=i+1;j<n;j++){
  
                int third = -(arr[i] + arr[j]);
                if (hashset.contains(third)) {
                    List<Integer> temp = Arrays.asList(arr[i],arr[j],third);
                    temp.sort(null);
                    st.add(temp);
                }
                hashset.add(arr[j]);
            }
        }
        List<List<Integer>> ans = new ArrayList<>(st);
        return ans;

    }
    public static void main(String[] args) {
        int arr[] = {2,-2,0,3,-3,5};
        List<List<Integer>> ans = three_Sum(arr);
        System.out.println(ans);
    }
}
