package interviews_question_partice;

import java.util.Arrays;

public class second_largest {
    static void main(String[] args) {
        int [] arr={10,20,4,45,99};

        Arrays.sort(arr);
        System.out.println("second largest number " + arr[arr.length-4]);
    }
}
