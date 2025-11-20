package arrays;


import java.util.*;

public class smallest_and_largest {
    static int[] smallestandlarhgest(int[] arr){
        Arrays.sort(arr);
        int [] ans={arr[0],arr[arr.length-1]};
        return ans;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arrays");
        int n=sc.nextInt();
        int [] arr= new int[n];

        System.out.println("Enter " + n + " elements");
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();

        }
       int [] ans= smallestandlarhgest(arr);
        System.out.println("smallest : " + ans[0]);
        System.out.println("largest : "  + ans[1]);
    }
}
