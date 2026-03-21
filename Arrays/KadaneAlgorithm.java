package Arrays;

public class KadaneAlgorithm {                                          //maxi subarray sum;
    public static void main(String[] args) {
//        int arr[]={-2,-3,4,-1,-2,1,5,-3};
            int arr[]={1,1,1,1,-12,1,1};
        int max=Integer.MIN_VALUE;
        int sum=0;
        int start=0;
        int sstart=0;
        int send=0;
        for (int i = 0; i < arr.length; i++) {

            // Whole for block can be replaced with this 2 lines
            //  currentSum = Math.max(nums[i], currentSum + nums[i]);
            //   maxSum = Math.max(maxSum, currentSum);

            if(sum==0) start=i;
            sum+=arr[i];

            if(sum>max)
            {
                max=sum;
                sstart=start;
                send=i;
            }
            if(sum<0)
            {
                sum=0;
            }
        }
        System.out.println(max);
        System.out.println("sub array starts from index: "+sstart+" -> "+send);
    }
}
