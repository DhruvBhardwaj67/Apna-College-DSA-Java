import java.util.*;
public class maxSubarraySum {
	public static void printmaxSubarray(int num[]) {
		int currSum = 0;
		int maxSum = Integer.MIN_VALUE;
		int prefix[] = new int[num.length];
		
		//Calculate Prefix Array
		for(int i = 1; i < prefix.length; i++) {
			prefix[i] = prefix[i-1] + num[i];
		}
		
		for(int i=0; i<num.length; i++) {
			for(int j = 0; j < num.length; j++) {
				currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i-1];
				if(maxSum < currSum) {
					maxSum = currSum;
				}
			}
		}
		System.out.println("max sum = "+maxSum);
		
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int n = input.nextInt();
		int[] num = new int[n];
		for (int i = 0; i < num.length; i++) {
			num[i] = input.nextInt();
		}
		printmaxSubarray(num);
		input.close();

	}
	

}
