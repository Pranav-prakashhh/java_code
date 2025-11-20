package interviews_question_partice;

public class reverse_string {
    static void main(String[] args) {
        String str ="Pranav";
        String reversed="";

        for (int i=str.length()-1;i>=0;i--){
            reversed+=str.charAt(i);
        }
        System.out.println("reversed string : " + reversed);
    }
}
