package Arrays;

public class RotatingArray {                  //Left Rotation {Brute force approch}
    public static void rotate(int[] nums, int d) {
        int n=nums.length;
        d=d % n;
        int temp[]=new int[d];
        for(int i=0;i<d;i++)
        {
            temp[i]=nums[i];                                     //Left Rotation
        }

        int m=d;
        for(int i=d;i<n;i++)
        {

            nums[i-m]=nums[i];
        }

         int j=0;
         for(int i=n-d;i<n;i++)
         {
             nums[i]=temp[j];
             j++;
         }

    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        int k=3;
        rotate(arr, k);
        for(int x:arr)
        {
            System.out.print(" "+x);
        }
    }
}
