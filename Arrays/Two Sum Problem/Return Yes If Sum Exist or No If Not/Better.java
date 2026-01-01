//Better Approach -- Using Hashing
//Create Map 
//Iterate through the array and initialize num with arr[i]
//If target is given and current element is num then more_needed = target - num;
//If map contain more needed return YES else add arr[i] to map at index i
//If more_needed not found then return NO 
//Time Complexity --O(N*logN) 
//Space Complexity -- O(N)
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Better {
    static String twoSum(int arr[],int target){
        Map<Integer,Integer> mpp = new HashMap<>();
        int n = arr.length;
        for(int  i=0 ; i<n ; i++){
            int num = arr[i];
            int more_needed = target-num;
            if (mpp.containsKey(more_needed)) {
                return "Yes";
            }
            mpp.put(arr[i],i);
        }
        return "No";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        String ans = twoSum(arr,target);
        System.out.println(ans);
    }   
}
