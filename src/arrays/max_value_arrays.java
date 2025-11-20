package arrays;
class maxarrays{
    void maximum_value(){
        int [] arr={3,5,2,7,1,9,6};
        int ans=0;

        for (int i=0;i<arr.length;i++){
            if(arr[i] > ans){
                ans =arr[i];
            }
        }
        System.out.println("maximum : " + ans);
    }
}
public class max_value_arrays {
    public static void main(String[] args) {
        maxarrays sc = new maxarrays();
        sc.maximum_value();

    }
}
