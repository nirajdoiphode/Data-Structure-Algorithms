package Arrays;

public class BuyAndSellStocks {
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};

        int n =prices.length;
        int min=prices[0];
        int maxprofit=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("\n\n\n Iteration : "+i);
            int cost=prices[i]-min;
            System.out.println("cost: "+cost);
            maxprofit=Math.max(maxprofit, cost);
            System.out.println("profit: "+maxprofit);
            min=Math.min(min,prices[i]);
            System.out.println("min: "+min);

        }
        System.out.println(maxprofit);
    }
}
