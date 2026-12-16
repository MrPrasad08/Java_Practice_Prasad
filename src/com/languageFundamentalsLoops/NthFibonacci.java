package com.languageFundamentalsLoops;

import java.util.Scanner;

public class NthFibonacci {
	static void fibonacci(int n) {
		int a = 0;
		int b = 1;
		int c = 0;
		System.out.print(a + " " + b + " ");
		for (int i = 1; i <= n; i++) {
			c = a + b;
			System.out.print(c + " ");
			a = b;
			b = c;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();

		fibonacci(n);
		sc.close();
	}
}
