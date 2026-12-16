package Hash;

import java.util.Collection;
import java.util.Collections;                       //Question dident solved..     Step1-lec 6- prob 2
import java.util.HashMap;

public class HashMapDemo2 {
    public static void main(String[] args) {
        int arr[]={10,2,10,15};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i = 0; i < arr.length; i++){
             if(map.containsKey(arr[i]))
             {
                 map.put(arr[i],map.get(arr[i])+1);
             }
             else {
                 map.put(arr[i],1);
             }
        }

        System.out.println(Collections.max(map.values()));// max value
        System.out.println(Collections.min(map.values())); //min value
    }
}
