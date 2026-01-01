//Better Approach
//Declare three variable to count number of 0,1 and 2
//Manually edit the existing array in the range of paricular count of numbers
//Time Complexity --O(2N)
//Space Complexity --(1)
public class Better {
    static void sort_zeros_ones_twos(int arr[],int n){
        int count_0 = 0; 
        int count_1 = 0; 
        int count_2 = 0;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                count_0++;
            }
            else if(arr[i]==1){
                count_1++;
            }
            else if(arr[i]==2){
                count_2++;
            }
        }
        for(int i=0;i<count_0;i++)arr[i] = 0;
        for(int i=count_0;i<count_0+count_1;i++)arr[i] = 1;
        for(int i=count_0+count_1;i<n;i++)arr[i] = 2;

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }       
    public static void main(String[] args) {
        int arr[] = {0,1,2,1,0,0,1,2};
        int n = arr.length;
        sort_zeros_ones_twos(arr,n);
    }    
}