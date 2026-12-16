package Arrays;

public class CountDigit {
    public static void main(String[] args)
    {
        int num=7789;
        int counter=0;
        while(num>0)
        {
           num= num/10;
            counter++;
        }
        System.out.println(counter);
    }
}
