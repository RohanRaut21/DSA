import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Optimal {
    static int[] twoSum(int arr[],int target){
        int ans[] = new int[2];
        ans[0] = -1; ans[1] = -1;
        Map<Integer,Integer> mpp = new HashMap<>();
        int n = arr.length;
        for(int  i=0 ; i<n ; i++){
            int num = arr[i];
            int more_needed = target-num;
            if (mpp.containsKey(more_needed)) {
                ans[0] = i;
                ans[1] = mpp.get(more_needed);
                return ans;
            }
            mpp.put(arr[i],i);
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        int ans[] = twoSum(arr,target);
        System.out.println(ans[0]+" "+ans[1]);
    }   
}
