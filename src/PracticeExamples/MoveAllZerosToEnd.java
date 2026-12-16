package PracticeExamples;

import java.util.Arrays;

public class MoveAllZerosToEnd {        //Move all zeros to end of array
    public static void main(String[] args)
    {
        int arr[]={1,2,0,1,0,4,0};
        int k=0;
        int n=arr.length-1;
        System.out.println("n="+n);
        for(int i=1;i<=n;i++)
        {
            if(arr[k]!=0)
            {
                k++;
            }
            else if (arr[i]!=0)
            {
                arr[k]=arr[i];
                arr[i]=0;

            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
