

class Optimal {
    static  int findMin(int[] nums) {
        int min = Integer.MAX_VALUE;
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low <= high){
            int mid = (low + high)/2;
            //If we reach sorted completely sorted space
            if(nums[low] <= nums[high]){
                min = Math.min(min,nums[low]);
                break;
            }

            //left sorted space
            if(nums[low] <= nums[mid]){
                min = Math.min(min,nums[low]);
                low = mid + 1;
            }
            //right sorted space
            else{
                min = Math.min(min,nums[mid]);
                high = mid - 1;
            }
        }
        return min;
    }
    public static void main(String[] args) {
        int arr[] = {7,8,9,1,2,3,4,5,6};
        int ans = findMin(arr);
        System.out.println(ans);
    }
}