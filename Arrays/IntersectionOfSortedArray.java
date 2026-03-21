package Arrays;

import java.util.ArrayList;

public class IntersectionOfSortedArray {                        //From sorted Array
    public static void main(String[] args) {
        int arr1[]={1,1,2,3,4,5};
        int arr2[]={2,3,4,4,5};

        int i=0;
        int j=0;
        ArrayList<Integer> intersec=new ArrayList <Integer>();
        while(i< arr1.length && j<arr2.length)
        {
            if(arr2[j]<arr1[i])
            {
                j++;
            }
            else if(arr1[i]<arr2[j])
            {
                i++;
            }
            else {
                intersec.add(arr1[i]);
                i++;
                j++;
            }
        }
        for(Integer x:intersec)
        {
            System.out.print(x+" ");
        }
    }
}
