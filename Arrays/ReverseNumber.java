package Arrays;

public class ReverseNumber {
    public static void main(String[] args) {
//        int x=7093;
//        int rev=0;
//        int lastDigit=0;
//        while(x>0)
//        {
//            lastDigit=x%10;
//            x=x/10;
//            rev=(rev*10)+lastDigit;
//        }
//        System.out.println(rev);


        int x=1534236469;
        int sign=(x>0)? 1: -1;
        x=Math.abs(x);
        int rev=0;
        int lastDigit=0;
        while(x>0)
        {
            lastDigit=x%10;
            x=x/10;
            rev=(rev*10)+lastDigit;
        }
        System.out.println( rev *sign);
    }
}
