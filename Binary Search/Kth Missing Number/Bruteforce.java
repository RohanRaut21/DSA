class Bruteforce{
    static int find_Kth_Missing_Element(int arr[],int k){
        int n = arr.length;
        for(int i=0;i<n;i++){
            if (arr[i] <= k) {
                k++;
            }
            else{
                break;
            }
        }
        return k;
    }
    public static void main(String[] args) {
        int arr[] = {5,7,10,12};
        int k = 7;
        int ans = find_Kth_Missing_Element(arr, k);
        System.out.println(ans);
    }
}