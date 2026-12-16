package Arrays;

public class ArmstrongNum {
    public static void main(String[] args) {
        int num=371;
        int dup=num;
        double sum=0;
        while(num>0)
        {
            int lastDigit=num%10;
            sum=sum+Math.pow(lastDigit,3);
            num=num/10;
        }
        System.out.println((int)sum);
    }
}
