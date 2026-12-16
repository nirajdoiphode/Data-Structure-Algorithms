package PracticeExamples;

import java.util.Arrays;

public class TwoSum {           //Two Sum : Check if a pair with given sum exists in Sorted Array
    public static void main(String[] args)
    {
        int arr[]={3,2,4};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int sum=6;
        int left=0; int right=(arr.length)-1;
        int i=0;
        while(left<=right)
        {
            int tempsum=arr[left]+arr[right];
            System.out.println("Left: "+left+"  Right: "+right);
            if(sum==tempsum)
            {
                System.out.println("Element Found at location: "+left+","+right);
                break;
            } else if (tempsum < sum) {
                left++  ;
            } else {
                right--;
            }
        }
    }
}
