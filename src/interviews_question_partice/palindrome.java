package interviews_question_partice;

public class palindrome {
    static void main(String[] args) {
        String str="madam";

        String revesed=new StringBuilder(str).reverse().toString();

        if (str.equals(revesed)){
            System.out.println("it is palidrome ");
        }else{
            System.out.println("it is not palidrome");
        }
    }
}
