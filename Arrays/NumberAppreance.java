package Arrays;

public class NumberAppreance {
    public static void main(String[] args) {            //Find the number that appears once, and other numbers twice.
        int arr[]={1,1,2,3,3,8,8};
        int xor=0;
        for(int x:arr)
        {
            xor=xor ^ x;
        }
        System.out.println(xor);
    }
}
