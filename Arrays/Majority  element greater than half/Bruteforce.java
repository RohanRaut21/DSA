//To fing majority element -- element that appears more than n/2 times
//Time Complexity = o(n^2)
//Space Complexity = O(1)
class Bruteforce{
    static int majority_element(int arr[]){
        int n = arr.length;
        
        for(int i=0;i<n;i++){
            int count = 0;
            for(int j=0;j<n;j++){
                if (arr[i] == arr[j]) {
                    count++;
                }
                if (count > n/2) {
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,1,1,1,2,1,3,1};
        int majority_element = majority_element(arr);
        System.out.println(majority_element);
    }
}