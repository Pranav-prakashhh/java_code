package arrays;

public class reverse_array {

    public static int[] reversearray(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        int j = 0;

        for (int i = n - 1; i >= 0; i--) {
            ans[j++] = arr[i]; // copy reversed elements into ans
        }

        return ans;
    }

    static void printarray(int[] arr) {
        for (int i = 0; i < arr.length; i++) { // use < instead of <=
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] ans = reversearray(arr); // use int[] here
        printarray(ans);
    }
}