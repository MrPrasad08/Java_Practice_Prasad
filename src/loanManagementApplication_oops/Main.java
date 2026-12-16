package loanManagementApplication_oops;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("*********** Welcome to the Loan Management System ************\n");

		boolean running = true;
		while (running) {
			System.out.println("\nEnter option which loan do you want.... :");
			System.out.println("\n1.Personal Loan \n2.Home Loan \n3.Bike Loan \n4.Education Loan \n5.Exit");
			int option = sc.nextInt();
			switch (option) {
			case 1:
				PersonalLoan.start();
				break;
			case 2:
				HomeLoan.greet();
				break;
			case 3:
				BikeLoan.greet();
				break;
			case 4:
				EducationLoan.greet();
				break;
			case 5:
				System.out.println("Thank you.. You are Exit !!");
				running = false;
				break;
			default:
				System.out.println("Enter valid option (1-5)...\n");
			}
		}
	}

}
