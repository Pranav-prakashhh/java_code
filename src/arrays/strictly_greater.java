package arrays;

import java.util.Scanner;

public class strictly_greater {
    static int countgreater_strictly(int [] arr,int x){
         int count=0;

         for (int i=0;i<arr.length;i++){
             if (arr[i]>x){
                 count++;
             }
         }
         return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array ");
        int n = sc.nextInt();
        int [] arr= new int[n];

        System.out.println("enter " + n + "elements");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter x");
        int x=sc.nextInt();

        System.out.println(" strictly greater than :" + countgreater_strictly(arr,x));
    }
}
