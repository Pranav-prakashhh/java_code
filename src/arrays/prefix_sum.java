package arrays;

import java.util.Scanner;

public class prefix_sum {
    static void printarray(int []arr){
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    static int[] makeprefixsumarray(int [] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            arr[i] = arr[i - 1] + arr[i];
        }
        return arr;
    }

     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the size of array");
         int n=sc.nextInt();
         int [] arr = new int[n];

         System.out.println("Enter " + n  + "elements ");
         for (int i=0;i<n;i++){
             arr[i]=sc.nextInt();
         }
         System.out.println("Input array");
         printarray(arr);

         int [] ans =makeprefixsumarray(arr);
         printarray(ans);
    }
}
