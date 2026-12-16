package PracticeExamples3;

public class Tp {
    public static void main(String[] arhs)
    {
        int n=334598;
        System.out.println((int)Math.log10(n)+1);// count digits

        int rev=0;
        while(n>0)
        {
            int ld=n%10;
            rev=rev*10+ld;
            n/=10;

        }
        System.out.println(rev);

    }
}
