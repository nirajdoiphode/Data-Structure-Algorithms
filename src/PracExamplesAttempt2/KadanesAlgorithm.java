package PracExamplesAttempt2;

public class KadanesAlgorithm {
    public static void main(String[] args) {
        int arr[]={1,-2,5,-8,6,-4,8,-2,5,3};
        int start=-1; int end=-1;
        int sum=0;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(sum==0)
            {
                start=i;
            }
            sum+=arr[i];
            if(sum<0)
            {
                sum=0;
            }
            if(sum>max)
            {
                max=sum;
                end=i;
            }

        }

        System.out.println("max="+max);
        System.out.println("Staring: "+start+" Ending: "+end);

    }
}
