package Arrays;

public class DutchNationalFlagAlgo {
    public static void main(String[] args) {
        int[] arr ={0,1,2,0,1,2,0,2,1,0,1,2};
        int low=0;
        int mid=0;
        int high=arr.length-1;
        while(mid<=high)
        {
            if(arr[mid]==0)
            {
                swap(arr,low,mid);
                low++;
                mid++;

            } else if (arr[mid]==1) {
                mid++;
            }
            else{
                swap(arr,mid, high);
                high--;
            }
        }
        for(int x:arr){
            System.out.print(x+" ");}
    }
    public static void swap(int arr[],int a, int b)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

    }
}
