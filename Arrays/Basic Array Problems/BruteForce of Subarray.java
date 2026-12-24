/***
 * Brute force
 */
import java.util.Scanner;

public class maxSubArray {
	public static void maxSubArrays(int num[]) {
		int currSum = 0;
		int maxSum = Integer.MIN_VALUE;
		for(int i = 0; i < num.length; i++) {
			for(int j = i; j < num.length; j++) {
				currSum = 0;
				for(int k = i; k <= j; k++) {
					currSum+=num[k];
				}
				System.out.println(currSum);
				if(maxSum < currSum) {
					maxSum = currSum;
				}
				System.out.println();
			}
			
		}
		System.out.println("max sum = "+maxSum);
		
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int n = input.nextInt();
		int[] num = new int[n];
		for(int i = 0; i < num.length;i++) {
			num[i] = input.nextInt();
		}
		maxSubArrays(num);
		input.close();
		
	}

}
