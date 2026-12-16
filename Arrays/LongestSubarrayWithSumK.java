package Arrays;

public class LongestSubarrayWithSumK {
    public static void main(String[] args) {                //For positive sub array only
        int arr[]={1,1,1,1,1,1,1,3,3};
        int left=0;
        int k=7;
        int right=0;
        long sum=arr[0];
        int maxlen=0;
        while(right<arr.length)
        {
            right++;
            while(left<=right && sum>k)
            {
                sum-=arr[left];
                left++;
            }
            if(sum==k)
            {
                maxlen=Math.max(maxlen,right-left);
            }
            if(right<arr.length)
            {
                sum+=arr[right];
            }
        }
        System.out.println("Max Len: "+maxlen);
    }
}
