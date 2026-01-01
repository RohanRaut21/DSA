//Optimal Approach
//Select first element and refer it as candidate
//If the same element appears the increment counter else decrement counter
//If counter reaches 0 the consider the current element as candidate and equate count to 1
public class Optimal {
static int majorityElement(int arr[]){
    int n = arr.length;
    int count = 0;
    int candidate = 0;
    for(int i=0;i<n;i++){
        if (count ==0) {
            count = 1;
            candidate = arr[i];
        }
        if (arr[i] == candidate) {
            count++;
        }
        else{
            count--;
        }
    }
    int count_1 = 0;
    for(int i=0;i<n;i++){
        if (arr[i] == candidate) {
            count_1++;
        }
        if (count_1 >n/2) {
            return candidate;
        }
    }
    return -1;
}
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        int ans = majorityElement(arr);
        System.out.println("The majority element is: " + ans);
    }
}
