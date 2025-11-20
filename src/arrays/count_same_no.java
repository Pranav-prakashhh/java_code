package arrays;

import java.util.Scanner;

public class count_same_no {
    static int countOccurrence(int [] arr, int x){
        int count=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==x){
                count++;
            }
        }
        return count;
    }

     public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter size of arrays");
         int n=sc.nextInt();
         int [] arr = new int[n];

         System.out.println("enter " + n + "elements");
         for (int i=0;i<arr.length;i++){
             arr[i]= sc.nextInt();

         }
         System.out.println("enter x");
         int x=sc.nextInt();
         System.out.println("count of x : " + countOccurrence(arr, x));
    }
}
