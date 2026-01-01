import java.util.*;
class Bruteforce{
    static double findMedianSortedArrays(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int left = 0;
        int right = 0;
        ArrayList<Integer> temp = new ArrayList<>();
        while(left < n && right <m){
            if(arr1[left] <= arr2[right]){
                temp.add(arr1[left]);
                left++;
            }
            else{
                temp.add(arr2[right]);
                right++;
            }
        }
        while(left < n){
            temp.add(arr1[left]);
            left++;
        }
        while(right < m){
            temp.add(arr2[right]);
            right++;
        }
        int l = temp.size();
        if(l % 2 == 1){
            return (double)temp.get(l/2);
        }
        return (double) (temp.get((l/2) -1) + temp.get(l/2))/2;
    }
    public static void main(String[] args){
        int[] arr1 = {1,3};
        int[] arr2 = {2,4};
        double ans = findMedianSortedArrays(arr1, arr2);
        System.out.println(ans);
    }
}