package String;

public class vowel_and_consonant {
   public static void main(String[] args) {
        String str=" java programming";
        int vowels=0,consonant=0;
        str=str.toLowerCase();
        for (int i=0;i<str.length();i++){
            char c=str.charAt(i);

            if ("aeiou".indexOf(c) !=-1){
                vowels++;
            }
            else if (c>='a' && c<='z'){
                consonant++;
            }
        }
       System.out.println("vowel =" + vowels);
       System.out.println("consonant =" + consonant);

    }
}
