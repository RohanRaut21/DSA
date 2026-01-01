//Rearrange the array elements alternately w.r.t signs assuming that number of positives and negatives are equal
//TC--O(N) + )(N/2)
//SC--O(N)
import java.util.ArrayList;

class Bruteforce{
    static int[] rearrangeBySign(int arr[]){
        int n = arr.length;
        
        //Creating seperate lists to store negative ans positive numbers sepeately
        ArrayList<Integer> pos = new ArrayList<>();     
        ArrayList<Integer> neg = new ArrayList<>();     

        //Seperating negative and positive numbers
        for(int i=0;i<n;i++){
            if (arr[i]>=0) {
                pos.add(arr[i]);
            }
            else{
                neg.add(arr[i]);
            }
        }

        //Adding positive numbers to even indices and negative to odd indices
        for(int i=0;i<n/2;i++){
            arr[2*i] = pos.get(i);
            arr[2*i+1] = neg.get(i);
        }
        return arr;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,-1,-3,4,-6};
        rearrangeBySign(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}