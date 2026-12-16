package PracticeExamples;

public class LongestSubArrayWithSumK {  //Longest Subarray with given Sum K(Positives)
    public static void main(String[] args)
    {
        int arr[]={2,3,5,1,9};
        int maxlen=0;
        int k=10;
        int left=0;
        int right=1;
        int sum=arr[left];
        int i=0;
        while(right<arr.length)
        {
            sum=sum+arr[right];
            System.out.println("Iteration "+i);
            i++;
            while(sum>k && left<=right)
            {
                sum=sum-arr[left];
                left++;
            }
           if (sum==k)
            {
                maxlen=Math.max(maxlen  ,(right-left)+1);
            }
           right++;

        }
        System.out.println("Max Length: "+maxlen);
    }
}
