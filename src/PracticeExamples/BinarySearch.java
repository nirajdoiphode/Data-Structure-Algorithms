package PracticeExamples;

public class BinarySearch {
    public static void main(String[] args)
    {
        int arr[]={3, 5, 8, 15, 19};
        int low=0; int high= arr.length-1;
        int mid=0; int target=9;
        while(low<=high)
        {
            mid=(low+high)/2;
            if(arr[mid]==target)
            {
                System.out.println("Element found at : "+mid+"\t locatoion");
                break;

            } else if (arr[mid]<target) {
                low=mid+1;
            }
            else {
                high=mid-1;
            }
        }

    }
}
