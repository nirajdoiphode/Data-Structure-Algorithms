package BinarySearch;

public class SearchInsertPosititon {
    public static void main(String[] args) {
        int arr[]={1,3,5,6};
        int target=2;
        int low=0;
        int high=arr.length-1;
        int ans=0;
        boolean flag=false;
        while(low<=high)
        {
            int mid=(low+high)/2;

            if(arr[mid]==target)
            {
                flag=true;
                ans=mid;
                break;
            }
            else if(arr[mid]>target)
            {
                ans=mid;
                high=mid-1;
            }
            else if(arr[mid]<target)
            {
                low=mid+1;
            }
        }
        if(flag)
        {System.out.println("Index: "+ans);}
        else{System.out.println("Element must be inserted at location: "+ans);}
    }
}
