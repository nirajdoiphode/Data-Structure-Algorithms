package Arrays;

import java.util.ArrayList;
import java.util.List;

public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr={10,22,12,0,3,6};
        int max=Integer.MIN_VALUE;
        List<Integer> ls=new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]>max)
            {
                max=arr[i];
                ls.add(arr[i]);
            }


        }
        System.out.println(ls);
    }
}
