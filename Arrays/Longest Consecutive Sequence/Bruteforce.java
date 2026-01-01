class Bruteforce{
    
    static boolean linearSearch(int arr[],int num){
        int n = arr.length;
        for(int i=0;i<n;i++){
            if (arr[i]==num) {
                return true;
            }
        }
        return false;
    }

    static int longest_Consecutive_Subquence(int arr[]){
        int longest = 1;
        int n = arr.length;
        for(int i=0;i<n;i++){
            int x = arr[i];
            int cnt =1;
            for(int j=0;j<n;j++){
                while((linearSearch( arr, x + 1)) == true){
                    cnt +=1;
                    x +=1;
                }
                longest = Math.max(longest, cnt);
            }
        }
        return longest;   
    }
    public static void main(String[] args) {
        int arr[] = {102,4,100,1,101,3,2,1};
        int max = longest_Consecutive_Subquence(arr);
        System.out.println(max);
    }
}