package Arrays;

public class SmallestInArray {          //Find second Smallest ELement in array.
    public static void main(String[] args) {
        int arr[]={10,33,5,44,2,12,1};
        int smallest=arr[0];
        int ssmallest= Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<smallest)
            {
                ssmallest=smallest;
                smallest=arr[i];
            }

        }
        System.out.println("Smallest: "+smallest+"\nSecond Smallest: "+ssmallest);
    }
}
