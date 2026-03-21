package Arrays;

public class MooresVotingAlgorithm {
    public static void main(String[] args) {
        int arr[]={7,5,7,5,2,7,7,5,2,7,7};
        int count=0;
        int ele=0;

        for(int i=0;i<arr.length;i++)
        {
            if(count==0)
            {
                ele=arr[i];
                count++;
            }
            else if(arr[i]==ele) {
                count++;
            }
            else {count--;}
        }
        int count1=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==ele)
            {
                count1++;}
        }
        System.out.println((count1>arr.length/2) ? "Element : "+ele+" count ="+count1: "Element not found");
    }
}
