package PracExamplesAttempt2;

import java.util.Arrays;

public class DutchNationalFlagAlgo {
    public static void main(String[] args) {;
        int arr[]={0,1,2,2,1,0,2,1,1,0,1,2};
        int low=0; int mid=0; int high=arr.length-1;

        while(mid<=high){
            if(arr[mid]==0)
            {
                swap(mid,low, arr);
                mid++;
                low++;
            }
            else if(arr[mid]==1)
            {
                mid++;
            }
//            if(arr[mid]==2)
            else
            {
                swap(mid,high,arr);
                high--;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static int[] swap(int a, int b, int[] arr)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

        return arr;
    }
}
