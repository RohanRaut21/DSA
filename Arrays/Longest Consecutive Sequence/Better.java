import java.util.Arrays;
public class Better {
    
    static int longest_Consecutive_Subquence(int arr[]){
        int n = arr.length;
        int longest = 1;
        int cnt  = 0;
        if(n==0)return 0;

        Arrays.sort(arr);
        
        int lastSmaller = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if ((arr[i]-1) == lastSmaller) {
                cnt++;
                lastSmaller = arr[i];
            }
            else if (arr[i] != lastSmaller) {
                cnt = 1;
                lastSmaller = arr[i];
            }
            longest = Math.max(longest, cnt);
        }
        return longest;
    }
    public static void main(String[] args) {
        int arr[] = {102,4,100,1,101,3,2,1};
        int max = longest_Consecutive_Subquence(arr);
        System.out.println(max);
    }
}
