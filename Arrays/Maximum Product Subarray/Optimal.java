
public class Optimal {
    static int max_Subarray_Product(int arr[]){
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        int pre_pro = 1;
        int suff_pro = 1;
        for(int i=0;i<n;i++){
            if(pre_pro == 0)pre_pro = 1;
            if(suff_pro == 0)suff_pro = 1;

            pre_pro *= arr[i];
            suff_pro *= arr[n-i-1];

            max = Math.max(max,Math.max(pre_pro, suff_pro));
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {2,3,-2,4};
        int ans = max_Subarray_Product(arr);
        System.out.println(ans);
    }
}
