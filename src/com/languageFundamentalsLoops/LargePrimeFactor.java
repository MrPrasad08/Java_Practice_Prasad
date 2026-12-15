package com.languageFundamentalsLoops;

public class LargePrimeFactor {
	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}
		return status;

	}
	static void factors(int n) {
		int largest = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				if (isPrime(i)) {
					System.out.print(i + " ");
					largest = i;
				}
			}
		}

		System.out.println("\n\nLargest Prime : " + largest);
	}

	public static void main(String[] args) {
		System.out.println("\n********** Largest Prime Factor **********\n");

		int n = 256;
		factors(n);
	}
}
