//How many times array is rotated == index of minimum in an array(unique elements)
class Solution{
    
    static int noOfArrayRotation(int arr[]){
        int n = arr.length;
        int index = -1;
        int min = Integer.MAX_VALUE;
        int low = 0;
        int high = n-1;
        while (low <= high) {
            int mid = (low + high)/2;

            //left sorted half
            if (arr[low] <= arr[mid]) {
                if (arr[low] <= min) {
                    index = low;
                    min = arr[low];
                }
                low = mid + 1;
            }

            //right sorted half
            else{
                if (arr[mid] <= min) {
                    index = mid;
                    min = arr[mid];
                }
                high = mid - 1;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int arr[] = {6,7,8,9,10,4,5};
        int ans = noOfArrayRotation(arr);
        System.out.println(ans);
    }
}