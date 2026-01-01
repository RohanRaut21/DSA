//Using linear search for bruteforce approach
//Compare array elements with the number form 1 to N linearly
//If number match then set flag==1 and break out 
//The value of i for which the flag is still zero is the missin number
//Time Complexity -- O(N^2)
//Space Complexity -- O(1)
class Brute{
    static int findMissingNumber(int arr[],int n){
        for(int i=1;i<=n;i++){
            int flag = 0;
            for(int j=0;j<n-1;j++){
                if (arr[j] == i) {
                    flag = 1;
                    break;
                }
            }
            if (flag ==0) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,7,8,9,10};
        int n = arr[arr.length-1];
        int ans = findMissingNumber(arr,n);
        System.out.println(ans);
    }
}