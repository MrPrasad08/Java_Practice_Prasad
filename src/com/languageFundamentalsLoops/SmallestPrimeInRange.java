package com.languageFundamentalsLoops;

import java.util.Scanner;

public class SmallestPrimeInRange {

	static boolean isPrime(int num) {
		boolean prime = true;
		if (num == 0 || num == 1) {
			return false;
		}
		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0) {
				prime = false;
				break;
			}
		}
		return prime;
	}

	static void primeNums(int start, int end) {
		//int count = 0;
		int max = 0;
		for (int i = start; i <= end; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
				//count++;
				if(i>=max) {
					max=i;
				}
			}
			

		}
		System.out.println("\n\nSmallest Prime from " + start + " and " + end + " is : " + max);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("\n*********** Smallest Prime Number In Given Range ***************\n");

		System.out.println("Enter starting index : ");
		int start = sc.nextInt();
		System.out.println("Enter ending range : ");
		int end = sc.nextInt();

		primeNums(start, end);
		sc.close();
	}
}
