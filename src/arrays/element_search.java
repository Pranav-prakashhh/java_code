package arrays;
class elementarrays{
    void element_search(){

        int [] arr={10,5,3,6,2,8,4};

        int x=2;
        int ans=-1;

        for (int i=0;i<arr.length;i++){
            if (arr[i] == x){
                ans =i;
                break;
            }
        }
        if (ans == -1){
            System.out.println("not found");
        }
        else {
            System.out.println("found " + x + " at index " + ans);
        }
    }
}
public class element_search {
   public static void main(String[] args) {
        elementarrays sc = new elementarrays();
        sc.element_search();
    }
}
