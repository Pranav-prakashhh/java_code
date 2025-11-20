package arrays;

import java.util.Scanner;

public class swap_two_integers {
    static void swap_two_integers(int a,int b){
        System.out.println("Original values before swap");
        System.out.println(" a  : " + a );
        System.out.println("b  : " + b);

        System.out.println("values after swap");
        int temp=a;
        a=b;
        b=temp;
        System.out.println(" a  : " + a );
        System.out.println("b  : " + b);
    }

    public static void main(String[] args) {
        int a=3;
        int b=9;
        swap_two_integers(a,b);

    }
}
