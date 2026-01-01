import java.util.ArrayList;

class Optimal {
    public static void main(String[] args) {
        int arr1[] = { 1, 3, 5, 7, 8 };
        int arr2[] = { 2, 3, 4, 5 };
        int n = arr1.length;
        int m = arr2.length;
        int i = 0;
        int j = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                ans.add(arr1[i]);
                i++;
                j++;
            }
        }
        for (int num : ans) {
            System.out.print(" " + num);
        }
    }
}