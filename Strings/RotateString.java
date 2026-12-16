package Strings;

public class RotateString {   //Check if one string is rotation of another
    public static void main(String[] args) {
        String str1="HelloWorld";
        String goal="lloWor";

        String str2=str1+str1;
        System.out.println(str2.contains(goal));

    }
}
