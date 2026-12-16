package PracticeExamples;

public class UpperBound {
    public static void main(String[] args)
    {
        int arr[]={1,2,3,3,5,8,8,10,10,11};
        int low=0; int high= arr.length-1;
        int mid=0; int target=10;
        while(low<=high)
        {
            mid=(low+high)/2;
            if(arr[mid]>target)
            {
                System.out.println("Element found at : "+mid+"\t locatoion");
                high=mid-1;

            } else  {
                low=mid+1;
            }

        }

    }
}
