import java.util.*;
public class buyAndSellStock {
	public static int buyAndSell(int prices[]) {
		int buyPrice = Integer.MAX_VALUE;
		int maxProfit = 0;
		
		for(int i = 0; i < prices.length; i++) {
			if(buyPrice < prices[i]) {
				int profit = prices[i] - buyPrice;
				maxProfit = Math.max(profit , maxProfit);
			}else {
				buyPrice = prices[i];
			}
		}
		return maxProfit;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int n = input.nextInt();
		int[] prices = new int[n];
		for(int i = 0; i < prices.length;i++) {
			prices[i] = input.nextInt();
		}
		System.out.print(buyAndSell(prices));
		input.close();
	}

}
