package PracExamplesAttempt2;

public class LongestSubarrayWithSumK {
    public static void main(String[] args)
    {
        int arr[]={9, -3, 3, -1, 6, -5};
        int sum=0;int len=0;int i=0;int j=0; int k=6;

        while(j<arr.length)
        {
            //System.out.println(arr[j]);
            if(sum<=k|| sum>=k)
            {
                sum+=arr[j];
                System.out.println(sum);
                if(sum==k)
                {
                    len=Math.max(len,(j-i)+1);
                }
                j++;
            }
//            if(sum>k)
//            {
//                sum-=arr[i];
//                i++;
//            }
        }

        System.out.println("Lenght:"+len);
    }

}
