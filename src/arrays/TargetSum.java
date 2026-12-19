package arrays;

public class TargetSum {
	public static void main(String[] args) {
		int[] arr = { 2, 5, 6, 3, 3, 1, 4, 9, 0 };
		int target = 6;

		for (int i = 0; i < arr.length-1; i++) {
			int sum = 0;
			for (int j = i+1; j < arr.length; j++) {
				sum = arr[i] + arr[j];

				if (sum == target) {
					System.out.print("(" + arr[i] + "," + arr[j] + "), ");
					break;
				}
			}
		}
	}
}
