import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Better {

    static List<List<Integer>> four_Sum(int arr[],int target){
        int n = arr.length;
        Set<List<Integer>> st = new HashSet<>();
        for(int i=0;i<n;i++){
            for (int j =i+1;j<n;j++) {
                Set<Integer> set = new HashSet<>();
                for(int k=j+1;k<n;k++){
                    int fourth = target-(arr[i] + arr[j] + arr[k]);
                    if (set.contains(fourth)) {
                        List<Integer> temp = Arrays.asList(arr[i],arr[j],arr[k],fourth);
                        temp.sort(null);
                        st.add(temp);
                    }
                    set.add(arr[k]);
                }
            }
        }
        return new ArrayList<>(st);
    }
    public static void main(String[] args) {
        int arr[] = {1,1,0,0,-1,-1,0,0};
        int target = 0;
         List<List<Integer>> ans = four_Sum(arr, target);
         System.out.println(ans);
    }
}
