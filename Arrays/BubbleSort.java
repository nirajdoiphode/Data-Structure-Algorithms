package Arrays;

import java.util.Arrays;
import java.sql.SQLOutput;

public class  BubbleSort {
    public static void main(String[] args) {
        int arr[]={10,33,5,44,2,88,1};
        int len=arr.length;
        System.out.println(Arrays.toString(arr));
        System.out.println("Lenght of array: "+len);
        bubbleSort(arr, len);
    }
    public static void bubbleSort(int arr[], int n)
    {
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1-i;j++)
            {
                if(arr[j+1]<arr[j])
                {
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int x:arr)
        {
            System.out.print(x+", ");
        }
    }
}
