package PracExamplesAttempt2;

import java.util.Arrays;

public class RotateArrayByN {
    public static void main(String[] args)
    {

        int arr[]={1,2,3,4,5,6,7};
        int k=10;
        int n=arr.length;
        k=k%n;

        reverse(arr, 0, n-1);
        reverse(arr, k, k-1);
        reverse(arr, k,n-1 );

        System.out.println(Arrays.toString(arr));
    }

    public static void reverse(int[] arr,int start,int end)
    {
        while (start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }

    }
}
