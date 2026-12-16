package PracticeExamples;

import java.util.Arrays;

public class RotateArrayByN {
    public static void main(String [] args)     //Rotate Element By n To Right
    {
        int arr[]={1,2,3,4,5,6,7};
        int n=2;
           for(int j=0;j<n;j++)
           {
               int temp=arr[arr.length-1];
               for(int i=arr.length-1;i>0;i--)
               {
                   arr[i]=arr[i-1];
               }
               arr[0]=temp;
           }
        System.out.println(Arrays.toString(arr));

    }
}
