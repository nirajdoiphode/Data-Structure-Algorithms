package PracticeExamples;

public class SecondLargest {
    public static void main(String[] args)
    {
        int arr[]={10,5,2,4,44,2,33,7};
        int largest=0;
        int secondLarge=0;
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]>largest )
            {
                largest = arr[i];
            }
        }
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>secondLarge && arr[i]<largest)
            {
                secondLarge=arr[i];
            }
        }
        System.out.println(secondLarge);
        System.out.println(largest);
    }
}
