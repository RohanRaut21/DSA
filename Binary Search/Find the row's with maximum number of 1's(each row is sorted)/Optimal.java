class Optimal{

    static int lb(int arr[], int x){
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] >= x) {
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return n-low;
    }
    static int maxNoOfOnes(int[][] mat){
        int index = -1;
        int max = -1;
        for(int i=0;i<mat.length;i++){
            int ones = lb(mat[i],1);
            if(ones > max){
                max = ones;
                index = i;  
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int[][] mat = {{0,0,1,1,1},{0,0,0,0,0},{0,1,1,1,1},{0,0,0,0,0},{0,1,1,1,1,}};
        int ans = maxNoOfOnes(mat);
        System.out.println(ans);
    }
}