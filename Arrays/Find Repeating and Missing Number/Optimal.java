//x-->repeating and y-->missing
// val1 = arr_sum - range_sum  --> x-y
// val2 = arr_sq_sum - range_sq_sum  --> x^2 - y^2
// val2 = val2/val1 --> x^2 - y^2/x-y    


public class Optimal {
    
    static void  find_Repeating_Missing(int arr[]){
        int n = arr.length;
        int arr_sum = 0;
        int arr_sq_sum = 0;
        
        int range_sq_sum = (n*(n+1)*(2*n+1))/6;
        int range_sum = (n*(n+1))/2;
        for(int i=0;i<n;i++){
            arr_sum+= arr[i];
            arr_sq_sum += arr[i] * arr[i];
        }

        int val1 = arr_sum - range_sum;
        int val2 = arr_sq_sum - range_sq_sum;

        val2 = val2/val1;

        int x = (val1 + val2) / 2;
        int y = val2 - x;
        System.out.println(x);
        System.out.println(y); 
    }
    public static void main(String[] args) {
        int arr[] = {4,3,6,2,1,1};
        find_Repeating_Missing(arr);
    }
}
