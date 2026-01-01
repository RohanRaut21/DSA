

class Single_Peak {
    
    static int find_Peak(int arr[]){
        int n = arr.length;
        int low = 1;
        int high = n - 2;

        if(n==1)return arr[0];

        if(arr[0] > arr[1])return arr[0];
        if(arr[n-1] > arr[n-2])return arr[n-1];
        
        while (low <= high) {
            int mid = (low + high)/2;

            if (arr[mid-1] < arr[mid] && arr[mid+1] < arr[mid]) {
                return arr[mid];
            }
            else if (arr[mid - 1] < arr[mid ]) {
                low = mid + 1;
            }
            else if(arr[mid] > arr[mid+1 ]){
                high = mid - 1;
            }
        }
        
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,5,1};
        int ans = find_Peak(arr);
        System.out.println(ans);
    }   
}
