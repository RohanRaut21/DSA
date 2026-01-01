
//Time Complexity --> O(n^2)
//Space Complexity --> O(1)
public class Bruteforce {
    
    static int  count_Inversion(int arr[]){
        int n = arr.length;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            for(int j = i+1; j<n; j++){
                if(arr[i] > arr[j])cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        int arr[] = {5,3,2,4,1};
        int ans = count_Inversion(arr);
        System.out.println(ans);
    }
}
