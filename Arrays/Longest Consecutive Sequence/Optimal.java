import java.util.*;
public class Optimal {
    
    static int longest_Consecutive_Subquence(int arr[]){
        int n = arr.length;
        if(n==0)return 0;
        int longest = 1;

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }

        for(int it:set){
            if (!set.contains(it-1)) {
                int cnt = 1;
                int x = it;
                while(set.contains(x+1)){
                    x = x+1;
                    cnt = cnt+1;
                }
                longest = Math.max(longest, cnt);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        int arr[] = {102,4,100,1,101,3,2,1};
        int max = longest_Consecutive_Subquence(arr);
        System.out.println(max);
    }
}
