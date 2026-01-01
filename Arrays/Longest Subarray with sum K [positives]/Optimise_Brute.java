//Time Complexity--O(N^2) 
//Space Complexity--O(1)
public class Optimise_Brute {
    static int longest_subarray_Length(int arr[],int n,int sum_given){
        int len = 0;
        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<n;j++){
                sum +=arr[j];
                if(sum == sum_given){
                    len = Math.max(len,j-i+1);
                }    
            }
        }
        return len;
    }
    public static void main(String[] args) {
        int n = 10;
        int arr[] = {1,2,3,1,1,1,1,4,2,3};
        int sum_given = 3;
        int len = longest_subarray_Length(arr,n,sum_given);   
        System.out.println(len);
    }
}
