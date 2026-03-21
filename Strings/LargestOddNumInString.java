package Strings;

public class LargestOddNumInString {
    public static void main(String[] args) {
        String str="0214638";

        for(int i=str.length()-1;i>=0;i--){
            if((str.charAt(i) - '0' )%2 !=0 ){
                System.out.println(str.substring(0,i+1));
                break;
            }
        }
    }
}
