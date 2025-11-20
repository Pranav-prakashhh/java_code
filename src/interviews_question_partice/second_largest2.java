package interviews_question_partice;

import java.util.Scanner;

public class second_largest2 {
    static int findmax(int [] arr){
        int mx=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++) {
            if (arr[i] > mx)
                mx=arr[i];
        }
        return mx;
    }
    static int findsecond_max(int [] arr){
        int mx=findmax(arr);

        for (int i=0;i<arr.length;i++){
            if (arr[i] == mx){
                arr[i]=Integer.MIN_VALUE;
            }
        }
        int second_max=findmax(arr);
        return second_max;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        int [] arr= new int[n];


        System.out.println("Enter " + n + "elements");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("second largest : " + findsecond_max(arr));
    }
}
