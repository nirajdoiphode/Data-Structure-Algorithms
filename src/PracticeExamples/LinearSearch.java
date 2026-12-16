package PracticeExamples;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args)
    {
        int arr[]={10,2,5,10,4,0,55,22,223};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter target value: ");
        int target=sc.nextInt();

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                System.out.println("Element Found at "+i+" Location");
                break;
            }
        }



    }
}
