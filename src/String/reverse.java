package String;

public class reverse {
    static void main(String[] args) {
        String str= "pranav";
        String rev="";
        for (int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        System.out.println("Reversed " + rev);
    }
}
