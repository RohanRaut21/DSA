class Ceil_Floor{
    
    static int find_floor(int arr[],int x){
        int ans = -1;
        int low = 0;
        int n = arr.length;
        int high = n-1;
        
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] <= x) {
                ans = arr[mid];
                low  = mid +1;
            }
            else{
                high = mid -1;
            }
        }
        return ans;
    }
    static int find_ceil(int arr[],int x){
        int ans = -1;
        int low = 0;
        int n = arr.length;
        int high = n-1;

        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] >= x) {
                ans = arr[mid];
                high = mid - 1;
            }
            else{
                low = mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int x = 30;
        int ceil= find_ceil(arr, x);
        int floor = find_floor(arr, x);
        System.out.println("Ceil : "+ceil);
        System.out.println("Floor : "+floor);
    }
}