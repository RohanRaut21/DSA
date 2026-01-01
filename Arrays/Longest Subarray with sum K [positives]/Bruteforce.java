//Bruteforce Approach
//Create very possible subarrays using two for loops
//Sum up that subarray using another for loop k
//Then compare k and sum if it seems equal the take max between len and (j-i+1) to determine longest subarray
//Time Complexity--O(N^3) 
//Space Complexity--O(1)
class Bruteforce{
    static int longest_subarray_Length(int arr[],int n,int sum_given){
        int len = 0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum = 0;
                for(int k=i;k<=j;k++){
                    sum +=arr[k];
                }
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
        int sum_given = 10;
        int len = longest_subarray_Length(arr,n,sum_given);   
        System.out.println(len);
    }
}