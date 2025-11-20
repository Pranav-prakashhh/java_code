package arrays;

import java.util.Scanner;

public class second_largest {
    static int find_max(int [] arr){
        int mx=Integer.MIN_VALUE;

        for (int i=0;i<arr.length;i++){
            if (arr[i]>mx){
                mx=arr[i];
            }
        }
        return mx;
    }
    static int second_max(int [] arr){
        int mx=find_max(arr);

        for (int i=0;i<arr.length;i++){
            if (arr[i] == mx){
                arr[i]=Integer.MIN_VALUE;
            }
        }
        int second_max=find_max(arr);
        return second_max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        int [] arr= new int[n];


        System.out.println("Enter " + n + " elements " );
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println(" second maximum elements :  " +second_max(arr));

    }
}
