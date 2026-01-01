import java.util.HashMap;

public class Optimal {
    
    static int no_Of_Subarray_With_Sum_K(int arr[],int K){
        int preSum = 0;
        int count = 0;
        int n = arr.length;
        HashMap<Integer,Integer> mpp = new HashMap<>();

        mpp.put(0, 1);

        for(int i=0;i<n;i++){
            preSum +=arr[i];

            int remove = preSum - K;
            
            count += mpp.getOrDefault(remove, 0);

            mpp.put(preSum,mpp.getOrDefault(preSum, 0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int K = 3;
        int arr[] = {1,2,3,-3,1,1,1,4,2,-3};
        int num = no_Of_Subarray_With_Sum_K(arr,K);
        System.out.println(num);
    }
}
