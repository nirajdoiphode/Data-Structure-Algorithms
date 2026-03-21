package BinarySearch;

public class FirstLastOccuranceOfDigit {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 8, 8, 11, 13};
        int target = 8;
        int lb= firstSeq(arr, target);
        int up=lastSeq(arr, target);
        if(lb==0 || arr[lb]!=target)
        {
            System.out.println("-1 -1");
        }
        else {
            System.out.println(""+lb+" , "+(up-1));
        }
        System.out.println("count= "+(up-lb));


    }

    public static int firstSeq(int arr[], int target) {

        int low = 0;
        int high = arr.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static int lastSeq(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }

        }
        return ans;
    }
}
