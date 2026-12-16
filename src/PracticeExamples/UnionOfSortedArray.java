package PracticeExamples;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class UnionOfSortedArray {
    public static void main(String[] args) {
        int arr1[] = {1,2,3,4,5,6,7,8,9,10};
        int arr2[] = {2,3,4,4,5,11,12};

        Set <Integer>s=new HashSet();
        for(int i=0;i<arr1.length;i++)
        {
            s.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++)
        {
            s.add(arr2[i]);
        }
    Object arr[]= s.toArray();
        System.out.println(Arrays.toString(arr));
    }
}
