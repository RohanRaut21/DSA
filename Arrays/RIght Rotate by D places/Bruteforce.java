import java.util.Scanner;

class Bruteforce {
    static void right_Rotate_by_D(int arr[], int n, int d) {
        d %= n;

        // Step 1: Store last d elements in temp
        int temp[] = new int[d];
        for (int i = 0; i < d; i++) {
            temp[i] = arr[n - d + i];
        }

        // Step 2: Shift remaining elements to the right
        for (int i = n - d - 1; i >= 0; i--) {
            arr[i + d] = arr[i];
        }

        // Step 3: Copy temp back to front
        for (int i = 0; i < d; i++) {
            arr[i] = temp[i];
        }

        // Step 4: Print result
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // array size
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // input array
        }

        System.out.println("Enter number of times to right rotate array:");
        int d = sc.nextInt();

        right_Rotate_by_D(arr, n, d);
        sc.close();
    }
}
