import java.util.Scanner;

public class kadansSubarray {
	public static void printKadanesSubarray(int num[]) {
		int ms = Integer.MIN_VALUE;
		int cs = 0;
		for(int i = 0; i < num.length; i++) {
			cs = cs+num[i];
			if(cs<0) {
				cs = 0;
			}
			ms = Math.max(cs, ms);
		}
		System.out.println("Our maximum subarray sum is : "+ms);
		
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int n = input.nextInt();
		int[] num = new int[n];
		for (int i = 0; i < num.length; i++) {
			num[i] = input.nextInt();
		}
		printKadanesSubarray(num);
		input.close();

	}

}
