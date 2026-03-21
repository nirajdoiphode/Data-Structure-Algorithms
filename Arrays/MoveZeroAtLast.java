package Arrays;

public class MoveZeroAtLast {               //move zero at last of array.
    public static void main(String[] args) {
        int arr[]={10,2,0,0,5,0,2};
        int n= arr.length;
        int j=-1;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==0)
            {
                j=i;
                break;
            }
        }

        for(int i=j+1;i<n;i++)
        {
            if(arr[i]!=0)
            {
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                j++;
            }
        }
        for(int x:arr)
        {
            System.out.print(x+" ");
        }
    }
}
