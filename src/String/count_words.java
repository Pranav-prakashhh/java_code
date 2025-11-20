package String;

public class count_words {
    public   static void main(String [] args) {
        String str= "java is an object oriented language";

        String [] words =str.split("\\s+");
        System.out.println("word count : " + words.length);
    }
}
