package Arrays;

import java.util.ArrayList;
import java.util.List;

public class RearrangeEleBySign {
    public static void main(String[] args) {
        int arr[]={3,-1,2,5,-4,-2,-5,-44};
       // EqualNumSign(arr);                    //if num of pos and neg is equal i.e(n/2) each
        NonEqualNumSign(arr);                      // if num of pos and neg are not equal

    }
    public static void EqualNumSign(int arr[])
    {
        int[] arr1=new int[arr.length];
        int pos=0; int neg=1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>0)
            {
               arr1[pos]=arr[i];
               pos+=2;
            }
            else {
                arr1[neg]=arr[i];
                neg+=2;
            }
        }
        for(int x:arr1)
        {
            System.out.print(x+" ");
        }

    }

    public static void NonEqualNumSign(int arr[])
    {
        List pos=new ArrayList();
        List neg=new ArrayList();

        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]<0)
            {
                neg.add(arr[i]);
            }
            else { pos.add(arr[i]);}
        }

        if(pos.size()> neg.size())
        {
            for(int i=0;i<neg.size();i++)
            {
                arr[2*i]= (int)pos.get(i);
                arr[2*i+1]= (int)neg.get(i);
            }
            int index= neg.size()*2;
            for(int i=neg.size();i< pos.size();i++)
            {
                arr[index]=(int)pos.get(i);
                index++;
            }
        }
        else {
            for(int i=0;i<pos.size();i++)
            {
                arr[2*i]= (int)pos.get(i);
                arr[2*i+1]= (int)neg.get(i);
            }
            int index= pos.size()*2;
            for(int i=pos.size();i< neg.size();i++)
            {
                arr[index]=(int)neg.get(i);
                index++;
            }
        }
        for(int x:arr)
        {
            System.out.print(x+" ");
        }


    }
}
