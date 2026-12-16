package PracExamplesAttempt2;

public class ReverseNumber {
    public static void main(String[] args) {
        int n=7789;
        int revNum=0;
        while(n>0)
        {
            int lastdigit=n%10;
            revNum=revNum*10+lastdigit;
            n=n/10;

        }
        System.out.println(revNum);
    }
}
