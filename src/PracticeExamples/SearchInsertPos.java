package PracticeExamples;

public class SearchInsertPos {
    public static void main(String[] args)
    {
        int arr[]={1,3,5,6};
        int low=0; int high=arr.length-1;
        int answer= arr.length; int target=7;

        while(low<=high)
        {
            int mid=(low+high)/2;
            if(arr[mid]>=target)
            {
                answer=mid;
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        System.out.println(answer);
    }
}
