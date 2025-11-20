package String;

public class remove_duplicate {
    public static void main(String[] args) {
        String str= "Programming";
        String result=" ";

        for (int i=0;i<str.length();i++){
            if (!result.contains(String.valueOf(str.charAt(i)))){
                result+=str.charAt(i);
            }
        }
        System.out.println("romove duplicate" +  result);
    }
}
