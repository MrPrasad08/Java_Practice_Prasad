package com.languageFundamentalsLoops;

import java.util.Scanner;

public class TestDemo1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number : ");

		int n = sc.nextInt();

		int result = sum(n);
		System.out.println("Sum of the numbers divisible by 3 and 5 : " + result);

		sc.close();
	}

	static int sum(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			if (i % 3 == 0 && i % 5 == 0) {
				sum += i;
			}
		}
		return sum;
	}
}
