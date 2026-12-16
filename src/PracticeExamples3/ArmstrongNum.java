package PracticeExamples3;

public class ArmstrongNum {
    public static void main(String[] args) {
        int num=1634;
        int onum=num;
        int sum=0;

        while(num>0)
        {
            int ld=num%10;
            sum+=Math.pow(ld,3);
            num/=10;
        }

        System.out.println(sum+"  "+onum);
    }
}
