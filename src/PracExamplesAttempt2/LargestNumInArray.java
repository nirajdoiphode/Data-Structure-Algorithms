package PracExamplesAttempt2;

public class LargestNumInArray {
    public static void main(String[] args)
    {
        int arr[]={10,2,5,0,5,444,5,4,55,5,5,59};
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
           if(arr[i]>max)
           {
               max=arr[i];
           }
        }
        System.out.println("max="+max);
    }
}
