package arraySorting;

import java.util.Scanner;

public class selectionSort{
	public static void printArr(int arr[]) {
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
			
	}
	public static void selectionSorts(int arr[]) {
		for(int i = 0; i < arr.length-1; i++) {
			int minPos = i;
			for(int j = i+1; j < arr.length; j++) {
				if(arr[minPos] > arr[j]) {
					minPos = j;
				}
			}
			int temp = arr[minPos];
			arr[minPos] = arr[i];
			arr[i] = temp;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of the Array : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i <= n-1; i++) {
			arr[i] = sc.nextInt();
		}
		selectionSorts(arr);
		printArr(arr);
		sc.close();
	}
}
