package arrays__2D;

public class RowSum {
	public static void main(String[] args) {
		int[][] arr = { { 5, 2, 8 }, { 0, 4, 1 }, { 3, 6, 7 } };

		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = 0; j < arr[i].length; j++) {
				sum = sum + arr[i][j];
			}
			System.out.println("Row " + i + " Sum is : " + sum);
		}
	}
}
