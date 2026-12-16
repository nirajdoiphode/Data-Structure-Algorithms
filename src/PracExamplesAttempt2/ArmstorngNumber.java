package PracExamplesAttempt2;

public class ArmstorngNumber {
    public static void main(String[] args) {
        int num=37;
        int originalNUm=num;
        double sum=0;

        while(num>0)
        {
            int lastdigit=num%10;
            sum=sum+Math.pow(lastdigit,3);
            num=num/10;
        }
        System.out.println("The sum is "+sum);
        if (sum==originalNUm)
        {
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

    }
}
