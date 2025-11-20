package arrays;

import java.util.Scanner;

public class rotate {

    static int[] rotate_array(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // in case k > n
        int[] ans = new int[n];
        int j = 0;

        // Copy last k elements to the front
        for (int i = n - k; i < n; i++) {
            ans[j++] = arr[i];
        }

        // Copy the first n - k elements
        for (int i = 0; i < n - k; i++) {
            ans[j++] = arr[i];
        }

        return ans;
    }

    static void printarray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter k:");
        int k = sc.nextInt();

        System.out.println("Original array:");
        printarray(arr);

        int[] ans = rotate_array(arr, k);
        System.out.println("Array after rotation:");
        printarray(ans);
    }
}
