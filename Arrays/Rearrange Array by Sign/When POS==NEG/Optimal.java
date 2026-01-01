
public class Optimal {
    static int[] rearrangeBySign(int arr[]){
        int n = arr.length;
        int posIndex = 0;
        int negIndex = 1;
        int ans[] = new int[n];

        for(int i=0;i<n;i++){
            if(arr[i]>=0){
                ans[posIndex] = arr[i];
                posIndex +=2;
            }
            else{
                ans[negIndex] = arr[i];
                negIndex +=2;
            }
        }
        return ans;    
    }
    public static void main(String[] args) {
        int arr[] = {1,2,-1,-3,4,-6};
        rearrangeBySign(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
