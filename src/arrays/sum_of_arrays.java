package arrays;

class array{
    void arrayexmp(){
        int [] arr1={1,5,3};
        int sum=0;

        for (int i=0;i<arr1.length;i++){
            sum += arr1 [i] ;
        }
        System.out.println("total sum : " + sum);
    }
}
public class sum_of_arrays {
   public static void main(String[] args) {
       array sc = new array();
       sc.arrayexmp();

    }
}
