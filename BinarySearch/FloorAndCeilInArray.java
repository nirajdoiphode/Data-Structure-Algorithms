package BinarySearch;

public class FloorAndCeilInArray {
    public static void main(String[] args)
    {       //floor= Largest num in array <= X(less or equal to x)
           // ceil=Smallest Num in array >= X(Greater or equal to X)

        int arr[]={10,20,30,40,50};
        int target=20;

        getFloorCeil(arr, target);





    }
    public static void getFloorCeil(int arr[], int target)
    {
        int low=0;
        int high=arr.length-1;
        int ceil=0;
        int floor=0;

        while(low<=high)
        {
            int mid=(low+high)/2;                   //simple logic
            if(arr[mid]>=target){
                ceil=mid;
                high=mid-1;
            }
            else
            {
                floor=mid;
                low=mid+1;
            }

        }
        System.out.println("Floor= "+arr[floor]+"  Ceil= "+arr[ceil]);




//        int mid=(low+high)/2;       another logic
//        if(arr[mid]==target)
//        {
//            System.out.println("Both Floor and Ceil is = "+arr[mid]);
//            break;
//
//        }
//        if(arr[mid]>=target){
//            ceil=mid;
//            high=mid-1;
//        }
//        if(arr[mid]<=target)
//        {
//            floor=mid;
//            low=mid+1;
//        }
//
//    }
//        System.out.println("Floor= "+arr[floor]+"  Ceil= "+arr[ceil]);
    }

}



