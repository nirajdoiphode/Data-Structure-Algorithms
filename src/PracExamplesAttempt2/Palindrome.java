package PracExamplesAttempt2;

public class Palindrome {
    public static void main(String[] args) {
        int num=10100;
        System.out.println(new Palindrome().ispalindrome(num));

    }
    public  boolean ispalindrome(int num)
    {
        int original=num;
        int revnum=0;
        while (num>0)
        {
            int lastDigit = num%10;
            revnum=revnum*10+lastDigit;
            num=num/10;
        }


        System.out.println("Reverse of "+original+" is "+revnum);
        if(original==revnum)
        {
            return true;
        }
        else {
            return false;
        }
    }
}
