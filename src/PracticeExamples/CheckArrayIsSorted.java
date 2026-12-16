package PracticeExamples;

public class CheckArrayIsSorted {//check if array is sorted or not is ascending order
    public static void main(String [] args)
    {
        int arr[]={10,20,30,40,50};
        boolean flag=true;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                flag=false;
            }
        }
        System.out.println((flag==true) ? "Array sorted": "Array not Sorted");

    }
}
