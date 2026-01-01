
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Optimal{
    static List<Integer> nextPermutation(List<Integer> arr){
        int n = arr.size();
        //Finding the sudden fall from second last element of an array
        int index = -1;
        for(int i=n-2;i>=0;i--){
            if (arr.get(i)<arr.get(i+1)) {
                index = i;
                break;
            }
        }
        //If we encounter last permutation then return the first possible permutation
        if (index == -1) {
            Collections.reverse(arr);
            return arr;
        }
        //Find the num greater than the index element from the reverse side of an array
        //Swap it with index element
        for(int i=n-1;i>index;i--){
            if(arr.get(i)>arr.get(index)) {
                int temp = arr.get(i);
                arr.set(i, arr.get(index));
                arr.set(index,temp);
                break;
            }
        }

        //Sorting the subarray after index element
        List<Integer> sublist = arr.subList(index + 1, n);
        Collections.reverse(sublist);
        return arr;
    }
    public static void main(String[] args) {
       List<Integer> arr = Arrays.asList(new Integer[] {2, 1, 5, 4, 3, 0, 0});
       List<Integer> ans = nextPermutation(arr);

       System.out.println(ans);
    }
}