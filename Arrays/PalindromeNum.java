package Arrays;

public class PalindromeNum {
    public static void main(String[] args) {
        int num=9999;
        int dup=num;
        int rev=0;
        while(num>0)
        {
            int lastDigit=num%10;
            num=num/10;
            rev=(rev*10)+lastDigit;
        }
        if(rev==dup)
        {
            System.out.println("Num is palindrome...");
            System.exit(0);
        }
        System.out.println("Not Palindrome");

    }
}
