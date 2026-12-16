package PracExamplesAttempt2;

public class CheckArrayIsSorted {
    public static void main(String[] argd)
    {
        int arr[]={1,2,3,4,588,6,7,8,9};
        boolean sorted=false;

        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                sorted=false;
                break;
            }
            else {
                sorted=true;
            }
        }

        if(sorted==true)
        {
            System.out.println("Sorted array");
        }
        else
        {
            System.out.println("Not sorted array");
        }

    }
}
