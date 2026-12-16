package PracticeExamples;

public class FloorCeilInSortedArray {
    public static void main(String[] args)
    {
        int arr[]={3, 4, 4, 7, 8, 10};
        int low=0; int high= arr.length-1;
        int target=8; int floor=0; int ceil=0;
        while (low<=high)
        { int mid=(low+high)/2;
            if(arr[mid]> target)
            {
                ceil=arr[mid];
                high=mid-1;
            }
            else if(arr[mid]< target)
            {
                floor=arr[mid];
                low=mid+1;
            }
            if (arr[mid]==target)
            {
                floor=ceil=arr[mid];
                break;
            }
        }
        System.out.println("floor: "+floor+"\tceil: "+ceil);
    }
}
