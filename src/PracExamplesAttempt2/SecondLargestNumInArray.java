package PracExamplesAttempt2;

public class SecondLargestNumInArray {
    public static void main(String[] args) {

        int arr[]={10,2,0,56,0,56,4,52,5,5,5336};
        int largest=arr[0];
        int slargest=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                slargest=largest;
                largest=arr[i];
            } else if (arr[i]>slargest && slargest<largest) {
                slargest=arr[i];

            }
        }
        System.out.println("largest="+largest+" slargest="+slargest);
    }
}
