package PracExamplesAttempt2;

public class BuyNSellStocks {

    public static void main(String[] args) {
        int [] arr={2,5,3,7,8,1,2,7,9,2,1};
        int min=arr[0]; int profit=0;

        for(int i=0;i<arr.length;i++){
            min=Math.min(min,arr[i]);
            int cost=arr[i]-min;
            profit=Math.max(profit,cost);
        }

        System.out.println(profit);
    }
}
