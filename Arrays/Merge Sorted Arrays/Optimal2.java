//Optimal approach by GAP method

public class Optimal2 {
    static void swapIfGreater(int arr1[],int arr2[],int ind1,int ind2){
        if (arr1[ind1] > arr2[ind2]) {
            int temp = arr1[ind1];
            arr1[ind1] = arr2[ind2];
            arr2[ind2] = temp;
        }
    }
    
    static void merge_Sorted_Arrays(int arr1[],int arr2[]){
        int n = arr1.length;
        int m = arr2.length;
        int len = n+m;
        int gap = (len/2) + (len%2);
        
        while(gap  >0){
            int left = 0;
            int right = left + gap;
            while(right < len){
                if (left<n && right >=n) {
                    swapIfGreater(arr1, arr2, left, right-n);
                }
                else if (left >=n) {
                    swapIfGreater(arr2, arr2, left-n, right-n);
                }
                else{
                    swapIfGreater(arr1, arr1, left, right);
                }
                left++;
                right++;
            }
            if(gap == 1)break;
            gap = (gap/2) + (gap%2);
        }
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
