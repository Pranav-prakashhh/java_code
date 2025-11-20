package String;

public class palindrome {
   public static void main(String[] args) {
        String str="madam";
        String rev= new StringBuilder(str).reverse().toString();

        if (str.equals(rev)){
            System.out.println("it is palindrome ");
        }
        else {
            System.out.println("it is not  palindrome ");
        }
    }
}
