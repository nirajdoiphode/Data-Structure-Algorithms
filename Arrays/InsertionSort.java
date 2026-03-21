package Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[]={10,33,5,44,2,88,1};
        int len=arr.length;
        insertionSort(arr, len);
    }
    public static void insertionSort(int arr[], int n)
    {
        for(int i=0;i<n;i++)
        {   int j=i;
           while(j>0 && arr[j-1]>arr[j])
            {
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                    j--;
            }
        }
        for(int x:arr)
        {
            System.out.print(x+", ");
        }
    }
}
