package BinarySearch;

public class FindNthRootOfInteger {
    public static void main(String[] args)
    {
        int answer=-1;
        int n=4; int num=69;
        int low=1; int high=num;
        
        while(low<=high)
        {
            int i=(low+high)/2;
            int tempRes=product(i,n);
            if(tempRes==num)
            {
                answer=i;
                break;
            }
            else{
                high=i-1;
            }
        }
        System.out.println(answer);
    }
    
    public static int product(int i, int n)
    {
        int temp=1;
        for (int j = 1; j <= n; j++) {
            temp= temp*i;
            
        }
        return temp;
    }
}
