package Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={10,33,5,44,2,88,12,1};
        int len=arr.length;
      //  System.out.println(len);
        selectionSort(arr,len);
    }
    public static void selectionSort(int arr[],int n)
    {
        for(int i=0;i<n;i++)
        {
            int min=i;
            for(int j=i;j<n;j++)
            { //System.out.println("j= "+arr[j]+"  at index:"+j);
                if(arr[j]<arr[min])
                {
                    min=j;
                }
               // System.out.println("min="+arr[min]);
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        for(int x:arr)
        {
            System.out.print(x+" ,");
        }
    }
}
