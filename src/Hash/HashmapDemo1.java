package Hash;
import java.util.HashMap;
import java.util.Map;

public class HashmapDemo1 {
    public static void main(String[] args) {
        int arr[]={10,15,10,2,15,2};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            if(map.containsKey(arr[i]))
            {

                map.put(arr[i] , map.get(arr[i])+1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            System.out.println(entry.getKey()+"  "+ entry.getValue());
        }
    }
}
