package com.languageFundamentalsLoops;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number : ");
		int num = sc.nextInt();

		boolean status = isPrime(num);

		if (status) {
			System.out.println("Prime");
		} else {
			System.out.println("Not Prime");
		}
		sc.close();
	}

	static boolean isPrime(int num) {
		boolean status = false;
		int count = 0;
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				count++;
			}
		}
		if (count == 1) {
			status = true;
		}
		return status;
	}

}
