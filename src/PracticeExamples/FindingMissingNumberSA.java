package PracticeExamples;

public class FindingMissingNumberSA { //Finding missing number form sorted array
    public static void main(String[] args) {
        int arr[]={1,2,3,5};
        int n=arr.length+1;    //+1 is used as fix, as array has one missing element hence size of array is less than 1

        int TotalSum=(n*(n+1))/2;
        System.out.println(n);
        int sum=0;
        for (int i = 0; i < arr.length; i++) {

            sum+=arr[i];
        }
        System.out.println("Missing value is : "+(TotalSum-sum));

                // OR OR OR OR OR OR  OR OR OR OR OR OR  OR OR OR OR OR OR

//        int xor=0;
//        for(int i=0;i<arr.length;i++)
//        {
//            xor=xor^arr[i];
//        }
//
//        System.out.println(xor+1);
    }
}
