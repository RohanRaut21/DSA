import java.util.ArrayList;

class Brute {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 3, 7, 9};
        int arr2[] = {2, 2, 3, 3, 5, 5, 8, 9};

        int n = arr1.length;
        int m = arr2.length;

        int[] visited = new int[m];
       
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((arr1[i] == arr2[j]) && visited[j] == 0) {
                    ans.add(arr1[i]);
                    visited[j] = 1;
                    break;
                }
                if (arr2[j] > arr1[i]) {
                    break;
                }
            }
        }

        System.out.print("Intersection: ");
        for (int num : ans) {
            System.out.print(num + " ");
        }
    }
}
