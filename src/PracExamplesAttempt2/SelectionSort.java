package PracExamplesAttempt2;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={10,12,4,42,19,71,2};
        int min=0;

        for(int i=0;i<arr.length;i++){
            min=i;
            for(int j=i;j<arr.length;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }

        System.out.println(arr.toString());
    }
}
