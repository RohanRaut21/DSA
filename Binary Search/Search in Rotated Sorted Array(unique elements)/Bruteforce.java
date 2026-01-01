//Search in Rotated Sorted Array(unique elements)
//Using linear Search
//Time complexity = O(n^2)
class Bruteforce{

    static int search_Element(int arr[],int target){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {7,8,9,1,2,3,4,5,6};
        int target = 1;
        int ans = search_Element(arr, target);
        System.out.println(ans);
    }
}