package String;

public class first_non_repeated_character {
    public static void main(String[] args) {
        String str="swiss";

        for (int i=0;i<str.length();i++){
            if (str.indexOf(str.charAt(i)) == str.lastIndexOf(str.charAt(i))){
                System.out.println("fist non repeated character : " + str.charAt(i));

                break;
            }
        }
    }
}
