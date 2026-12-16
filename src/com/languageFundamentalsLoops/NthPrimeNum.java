package com.languageFundamentalsLoops;

import java.util.Scanner;

public class NthPrimeNum {

	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}

		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number limit : ");
		int n = sc.nextInt();

		System.out.println("enter number to nth prime : ");
		int a = sc.nextInt();

		int num = 0;
		int count = 0;
		for (int i = 0; i <= n; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
				count++;

				if (count == a) {
					num = i;
				}
			}
		}

		System.out.println("\n\n");
		System.out.println(a + "th Prime number : " + num);

		sc.close();
	}
}
