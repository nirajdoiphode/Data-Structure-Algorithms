package PracExamplesAttempt2;

import java.util.Arrays;

public class MoveZerosToEnd {
    public static void main(String[]args)
    {
        int arr[]={1,2,0,0,0,0,0,0,0,3,0,2,50,0,0,2,5};

        int j=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                j=i;
                break;
            }
        }
        for(int i=j;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j++;

            }


        }
        System.out.println(Arrays.toString(arr));
    }
}
