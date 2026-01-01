
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//4 Sum - Return all possible unique quads which gives the sum equal to target
//Bruteforce Approach
//In this problem we are going to generate all possible quads whose sum is equal to target
//Then sort the quads and add it to Set so that each quad should be unique
class Bruteforce{

    static List<List<Integer>> four_Sum(int arr[],int target){
        int n = arr.length;
        Set<List<Integer>> ans = new HashSet<>();
        for(int i=0;i<n;i++){
            for (int j = i+1; j < n; j++) {
                for (int k = j+1; k < n; k++) {
                    for(int l = k+1 ; l < n ; l++){
                        long sum = arr[i] + arr[j] + arr[k] + arr[l];
                        if ( sum == target) {
                            List<Integer> temp = Arrays.asList(arr[i],arr[j],arr[k],arr[l]);
                            temp.sort(null);
                            ans.add(temp);
                        }
                    }
                }
            }
        }
        
        return new ArrayList<>(ans);
    }
    public static void main(String[] args) {
        int arr[] = {1,1,0,0,-1,-1,0,0};
        int target = 0;
        List<List<Integer>> ans = four_Sum(arr, target);
        System.out.println(ans);
    }
}