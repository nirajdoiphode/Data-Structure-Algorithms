package Arrays;

import java.util.Arrays;

public class FindMissingNumber {                                    //From sorted Array
    public static void main(String[] args) {
        int arr[]={2,1,3,4,6};
        Arrays.sort(arr);
        int n= arr[(arr.length-1)];
        int sum=(n*(n+1))/2;
        int arrSum=0;
        for(int i=0;i<arr.length;i++) {
            arrSum+=arr[i];
        }
        System.out.println("Missing Number is : "+(sum-arrSum));
    }
}
