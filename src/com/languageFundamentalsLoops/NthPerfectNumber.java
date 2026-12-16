package com.languageFundamentalsLoops;

import java.util.Scanner;

public class NthPerfectNumber {

	static boolean isPerfect(int n) {
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		return sum == n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the place : ");
		int place = sc.nextInt();
		int count = 1;
		int i = 1;
		while (count <= place) {

			if (isPerfect(i)) {
				count++;
			}

			if (count == place) {
				System.out.println(place + "th perfect number : " + i);
				break;
			}
			i++;

		}

		sc.close();
	}
}
