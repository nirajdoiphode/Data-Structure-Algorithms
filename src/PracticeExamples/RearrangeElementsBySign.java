package PracticeExamples;

import java.util.ArrayList;
import java.util.Arrays;

public class RearrangeElementsBySign {
    public static void main(String[] args)
    {
        int arr[]={1,2,-3,-1,-2,3};
       int result[]=new int[arr.length];
       int j=0;int k=1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>0)
            {
                result[j]=arr[i];
                j+=2;
            } else if (arr[i]<0) {
                result[k]=arr[i];
                k+=2;
            }
        }
        System.out.println(Arrays.toString(result));
    }
}
