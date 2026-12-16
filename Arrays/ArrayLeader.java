package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayLeader {      //GFG
    public static void main(String[] args)
    {
        int arr[]={30, 10, 10, 5};
        int max=0;
        List result=new ArrayList<Integer>();
        for(int i=arr.length-1;i>=0;i--)
        {
            if(arr[i]>=max)
            {
                result.add(arr[i]);
                max=arr[i];
            }
        }

        Collections.reverse(result);
        System.out.println(result);
    }
}
