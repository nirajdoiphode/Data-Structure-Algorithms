package PracExamplesAttempt2;

public class MaxConsecutiveOnes {
    public static void main(String[] args) {

        int count=0;
        int max=0;
        int arr[]={0,0,0,0,1};

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                count++;
            }
            if(arr[i]==0)
            {
                count=0;
            }
            if(count>max)
            {
                max=count;
            }
        }
        System.out.println("Max Consecutive one's: "+max);
    }
}
