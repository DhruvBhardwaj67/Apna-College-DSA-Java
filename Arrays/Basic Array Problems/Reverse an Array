import java.util.*;

public class Subarray {
	public static void reverseArray(int num[]) {
		int start = 0;
		int end = num.length - 1;

		while (start < end) {
			int temp = num[start];
			num[start] = num[end];
			num[end] = temp;

			start++;
			end--;
		}
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the size of the array : ");
		int n = input.nextInt();
		int[] num = new int[n];
		for (int i = 0; i < num.length; i++) {
			num[i] = input.nextInt();
		}

		reverseArray(num);

		System.out.print("Reversed array : ");
		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		input.close();
	}
}
