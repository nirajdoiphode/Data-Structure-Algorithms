package PracExamplesAttempt2;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int arr[]={2,7,5,10,22,3,4};
        int i=0;int j=arr.length-1; int target=9;

        Arrays.sort(arr);

        while(i<j)
        {
            if(arr[i]+arr[j]>target)
            {
                j--;
            }
            if(arr[i]+arr[j]<target)
            {
                i++;
            }
            if(arr[i]+arr[j]==target)
            {
                System.out.println("Indexes are: "+i+" ,"+j);
                break;
            }
        }
    }
}
