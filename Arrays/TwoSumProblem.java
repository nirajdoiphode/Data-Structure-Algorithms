package Arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumProblem {                //can also be done using hashmap
    public static void main(String[] args) {
        //hashmap (optimal)
        int arr[]={5,2,3,4,88,2,1};
        int target=5;
        HashMap<Integer,Integer> nummap=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            int needed=target-arr[i];
            if(nummap.containsKey(needed))
            {
               // return new int[] {nummap.get(needed),i};
                System.out.println(nummap.get(needed)+""+i);
            }
            else{nummap.put(arr[i],i);}
        }







        //TWO Pointer approch
//        int arr[]={5,2,3,4,88,2,1};
//        Arrays.sort(arr);
//        for(int x:arr){
//            System.out.print(x+" ");}
//        int left=0;
//        int right=arr.length-1;
//        int target=3;
//        while(left<right)
//        {
//            int sum=arr[left]+arr[right];
//
//            if(sum==target)
//            {
//                System.out.println("\nElements are: "+arr[left]+", "+arr[right]);
//            }
//            if(sum<target)
//            {left++;}
//            else
//            { right--;}
//        }
//
//
//
//




    }



}
