import java.util.Arrays;

public class Optimal1 {

    static void merge_Sorted_Arrays(int arr1[],int arr2[]){
        int n = arr1.length;
        int m = arr2.length;
        int left = n-1;
        int right  = 0;

        while (left >= 0 && right < m) {
            if(arr1[left] > arr2[right]){
                int temp = arr1[left];
                arr1[left] = arr2[right];
                arr2[right] = temp;
                left--;
                right++;
            }
            else{
                break;
            }
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
    }
    public static void main(String[] args) {
        int arr1[] = {1,3,5,7};
        int arr2[] = {0,2,6,8,9};

        merge_Sorted_Arrays(arr1, arr2);
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i]+" ");
        }
    }
}
