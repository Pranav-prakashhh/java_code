package arrays;

import java.util.Scanner;

public class sorted_or_not {
    static boolean sorted(int [] arr ){
        boolean check=true;

        for (int i=1;i<arr.length;i++){
            if (arr[i] < arr[i-1]){
                check = false;
            }
        }
        return check;
    }

      public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter the size of array ");
          int n=sc.nextInt();
          int [] arr= new int[n];

          System.out.println(" enter " + n + " elements");
          for (int i=0;i<arr.length;i++){
              arr[i]=sc.nextInt();
          }
          System.out.println("is sorted " + sorted(arr));
    }
}
