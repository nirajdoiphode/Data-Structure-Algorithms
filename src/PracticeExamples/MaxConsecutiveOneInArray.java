package PracticeExamples;

public class MaxConsecutiveOneInArray { //Maximum Consecutive One's in array
    public static void main(String[] args) {
        int arr[]={1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        int count=0;
        int maxCount=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                count=0;
            }
            if (arr[i]==1){
                count++;

            }
           if(maxCount<count){maxCount=count;}
        }
        System.out.println("Maximum Consecutive One's: "+maxCount);
    }
}
