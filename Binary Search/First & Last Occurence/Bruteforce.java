//Bruteforce -- Using linear search
class Bruteforce{

    static int[] first_Last_Occurence(int arr[],int num){

        int first = -1;
        int last = -1;
        int ans[] = new int[2];
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] == num) {
                if(first == -1)first = i;
                last = i;
            }
        }
        ans[0] = first;
        ans[1] = last;
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {2,4,6,8,8,8,11,13};
        int num = 8;
        int ans[] = first_Last_Occurence(arr, num);

        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}