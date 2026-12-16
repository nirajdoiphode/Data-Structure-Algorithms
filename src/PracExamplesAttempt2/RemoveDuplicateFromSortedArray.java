package PracExamplesAttempt2;

import java.util.Arrays;

public class RemoveDuplicateFromSortedArray {       //ND Logic
    public static void main(String[] args)
    {
        int arr[]={1,1,2,2,2,3,3,3,4,4};
        int j=0;
        for(int i=1;i<arr.length-1;i++)
        {

            if(arr[i]>arr[j])
            {
                j++;
                arr[j]=arr[i];
            }
        }

        System.out.println(Arrays.toString(arr));
    }

}
