package com.languageFundamentalsLoops;

import java.util.Scanner;

public class MagicNumber {

	static boolean isMagic(int n) {
		boolean status = false;

		int sum = 0;
		while (n > 0) {
			int r = n % 10;
			n = n / 10;
			sum = sum + r;
		}
		if (sum > 9) {
			isMagic(sum);
		} else if (sum == 1) {
			System.out.println("Magic number ");
		} else {
			System.out.println("Not magic");
		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("\n*********** Magic Number **************\n");
		Scanner sc = new Scanner(System.in);
		int n = 28;

		boolean status = isMagic(n);
	}
}
