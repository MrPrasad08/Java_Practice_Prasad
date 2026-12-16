package com.languageFundamentalsLoops;

public class NeonNumber {
	
	public static void main(String[] args) {
		System.out.println("\n********* Neon Number ***********\n");
		int num = 1;

		int res = num * num;
		int sum = 0;
		while (res != 0) {
			int ele = res % 10;
			sum = sum + ele;
			res = res / 10;
		}

		if (sum == num) {
			System.out.println("Neon");
		} else {
			System.out.println("Not neon");
		}
	}
	
}
