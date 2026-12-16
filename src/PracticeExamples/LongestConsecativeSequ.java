package PracticeExamples;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecativeSequ {
    public static void main(String[] args)
    {
            int count=0; int largest=0;
            int arr[]={3, 8, 5, 7, 6};
            Set<Integer> set=new HashSet<>();
            for(int i=0;i<arr.length;i++)
            {
                set.add(arr[i]);
            }

            for(int i=0;i< arr.length;i++)
            {
                if(!set.contains(arr[i]-1))
                {
                    count++;
                    for(int j=1;j<arr.length;j++)
                    {
                        if(set.contains(arr[i]+j))
                        {
                            count++;
                        }
                        else {
                            count=0;
                            break;
                        }
                        largest=Math.max(count,largest);
                    }
                }
            }
            System.out.println(largest);
    }

}
