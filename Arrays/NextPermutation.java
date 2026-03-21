package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static java.lang.System.exit;

public class NextPermutation {
    public static void main(String[] args)
    {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2,1,5,4,3,0,0));
        int index=-1;
        int n= arr.size();
        for(int i=n-2;i>=0;i--)
        {
            if(arr.get(i)< arr.get(i+1))
            {
                index=i;
                System.out.println(arr.get(index));
                break;
            }
        }
        if(index==-1)
        {
            Collections.reverse(arr);
            exit(1);
        }

        for(int i=n-1;i>index;i--)
        {
            if(arr.get(i) > arr.get(index))
            {
                int temp = arr.get(i);
                arr.set(i, arr.get(index));
                arr.set(index, temp);
                break;

            }
        }

        List sublist= arr.subList(index+1, n);
        Collections.reverse(sublist);

        System.out.println(arr.toString());

    }
}
