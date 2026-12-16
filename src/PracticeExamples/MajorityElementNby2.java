package PracticeExamples;

public class MajorityElementNby2 {  // Moore’s Voting Algorithm
    public static void main(String[] args)
    {
        int arr[]={2,2,1,1,1,2,2};
        int ele=0; int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(count==0)
            {
                ele=arr[i];
                count++;
            }
            else if(ele==arr[i])
            {
                count++;
            }
            else if(ele!= arr[i])
            {
                count--;
            }
        }
        int elecount=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==ele)
            {
                elecount++;
            }
        }
        if(elecount> (arr.length/2)){
        System.out.println("Element: "+ele+" Occurance : "+elecount);}
    }
}
