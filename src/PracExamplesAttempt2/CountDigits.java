package PracExamplesAttempt2;

public class CountDigits {
    public static void main(String[] args) {
        long n=7499968607L ;
        int count=0;
        while(n>0)
        {
            long lastdigit=n%10;
            count++;
            n=n/10;
        }
        System.out.println(count);
    }
}
