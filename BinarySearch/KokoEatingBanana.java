package BinarySearch;
import java.util.Arrays;
public class KokoEatingBanana {
    public static void main(String[] args)
    {
        int arr[]={7, 15, 6, 3};
        Arrays.sort(arr);
        int low=1; int high=arr[arr.length-1];
        int hour=8;
        int answer=-1;

        while(low<=high)
        {
            int mid=(low+high)/2;
            int reqTime=eatingTime(arr,mid);
            if(reqTime<=hour)
            {
//                System.out.println("Require time: "+reqTime);
                answer=mid;
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        System.out.println("Min no. of banana need to eat: "+answer);
    }

    public static int eatingTime(int arr[], int eatingspeed)
    {
        int totalHours=0;
        for(int j=0;j<arr.length;j++)
        {
            totalHours+=Math.ceil( (double)arr[j]/eatingspeed);
        }

        return totalHours;
    }
}




//          Brute Force approch
//int arr[]={25, 12, 8, 14, 19};
//        Arrays.sort(arr);
//int max=arr[arr.length-1];
//int hour=5;
//
//        for(int i=1;i<=max;i++)
//        {
//int reqTime=eatingTime(arr,i);
//            if(reqTime<=hour)
//        {
////                System.out.println("Require time: "+reqTime);
//        System.out.println(i);
//                break;
//                        }
//                        }
//                        }
//
//public static int eatingTime(int arr[], int eatingspeed)
//{
//    int totalHours=0;
//    for(int j=0;j<arr.length;j++)
//    {
//        totalHours+=Math.ceil( (double)arr[j]/eatingspeed);
////            System.out.println(Math.ceil( (double)arr[j]/eatingspeed));
////            System.out.println(totalHours);
//    }
//
//    return totalHours;
//}