package PracExamplesAttempt2;

import java.util.ArrayList;
import java.util.List;

public class UnionOfTwoSortedArray {
    public static void main(String[] args)
    {
        int arr1[]={1,2,3,4,5,7,7,8,9,99};
        int arr2[]={2,2,3,4,4,5,6,1000};

        List<Integer> union=new ArrayList<Integer>();
        int i=0;
        int j=0;
        while(i< arr1.length && j<arr2.length)
        {
            if(arr1[i]<=arr2[j])
            {
                if(union.contains(arr1[i])==false)
                {
                    union.add(arr1[i]);
                }
                i++;
            }
            else{
                if(union.contains(arr2[j])==false)
                {
                    union.add(arr2[j]);
                }
                j++;
            }

        }
        while(i< arr1.length)
        {
            if(union.contains(arr1[i])==false)
            {
                union.add(arr1[i]);
            }
            i++;
        }
        while(j< arr2.length)
        {
            if(union.contains(arr2[j])==false)
            {
                union.add(arr2[j]);
            }
            j++;
        }

        System.out.println(union.toString());
    }
}
