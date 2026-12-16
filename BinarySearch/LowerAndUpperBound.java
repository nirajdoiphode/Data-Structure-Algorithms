package BinarySearch;

public class LowerAndUpperBound {
    public static void main(String[] args) {
        int arr[]={1,2,3,5,6,8,9,10,12,14,16};
        lowerBound(arr,5);
        upperBound(arr,5);
    }
    public static void lowerBound(int arr[], int target)          //smallest index such that arr[index]>= target
    {
        int low=0; int high=arr.length-1;
        int ans=0;
        while(low<=high)
        {
            int mid=(low+high)/2;
            if(arr[mid]>=target)
            {
                ans=mid;
                high=mid-1;
            }
            else {low=mid+1;}
        }
        System.out.println("Lower Bound: "+arr[ans]+" At Index: "+ans);
    }


    public static void upperBound(int arr[], int target)             //smallest index such that arr[index]> target
    {
        int low=0; int high=arr.length-1;
        int ans=0;
        while(low<=high)
        {
            int mid=(low+high)/2;
            if(arr[mid]>target)
            {
                ans=mid;
                high=mid-1;
            }
            else {low=mid+1;}
        }

        System.out.println("Upper bound: "+arr[ans]+" At Index: "+ans);

    }
}
