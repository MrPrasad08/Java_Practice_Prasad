package loanManagementApplication_oops;

import java.util.Scanner;

public class Loan {

	String name;
	int age;
	double salary;
	String pan;
	String aadhar;
	int cibil;
	double roi = 0;
	double wantedAmount;

	Scanner sc = new Scanner(System.in);

	public void getPersonDetails() {
		System.out.println("Enter your name : ");
		name = sc.nextLine();
		System.out.println("Enter your age : ");
		age = sc.nextInt();
		if (age < 18 && age > 100) {
			System.out.println("Your are not eligible for the loan...");
			System.out.println("Age must be 18+ ...");
		}

//		System.out.println("Enter your city, pincode and district : ");
//		System.out.println("City : ");
//		String city = sc.nextLine();
//		System.out.println("Pin Code : ");
//		int pinCode = sc.nextInt();
//		System.out.println("District : ");
//		String district = sc.nextLine();

	}

	public Double getSalary() {
		System.out.println("Enter your salary per month : ");
		salary = sc.nextDouble();
		return salary;
	}

	public boolean isAadhaarValid() {
		sc.nextLine();
		System.out.println("Enter your aadhaar number : ");
		aadhar = sc.nextLine();
		boolean aadharStatus = aadhar.matches("[2-9]{1}[0-9]{11}");
		return aadharStatus;
	}

	public boolean isPanValid() {
		System.out.println("Enter your PAN number : ");
		pan = sc.nextLine().toUpperCase();
		boolean panStatus = pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
		return panStatus;
	}

	public int getCibilScore() {
		System.out.println("Enter your cibil score :");
		cibil = sc.nextInt();
		return cibil;
	}

	public double getROI() {

		if (cibil >= 800 && cibil <= 900) {
			System.out.println("Excellent Cibil Score..!!");
			roi = 9.0;
		} else if (cibil >= 750 && cibil < 800) {
			System.out.println("Very Good Cibil Score..!!");
			roi = 11.0;
		} else if (cibil >= 700 && cibil < 750) {
			System.out.println("Good Cibil Score..!!");
			roi = 13.0;
		} else if (cibil >= 650 && cibil < 700) {
			System.out.println("Fair Cibil Score..!!");
			roi = 14.0;
		} else if (cibil >= 600 && cibil < 650) {
			System.out.println("Poor Cibil Score..!!");
			roi = 17.0;
		} else if (cibil >= 300 && cibil < 600) {
			System.out.println("High Risk Cibil Score..!!");
			System.out.println("Not Eligible for loan..");
		}
		return roi;
	}

	void loanDetails() {
		// sc.nextLine();
		System.out.println("\n*************************************");
		System.out.println("Do you want the loan... ? (y/n)");
		String str = sc.next().toLowerCase();

		if (str.equals("y")) {

			double loanAmount;
			if (cibil >= 800 && cibil <= 900) {
				loanAmount = 1200000;
				System.out.println("Available Loan : " + loanAmount);
				System.out.println("Enter how much loan you want : ");
				wantedAmount = sc.nextDouble();

				if (wantedAmount > 1200000) {
					System.out.println("More than 1200000 not applicable..!!");
				}

			} else if (cibil >= 750 && cibil < 800) {
				loanAmount = 1000000;
				System.out.println("Available Loan : " + loanAmount);
				System.out.println("Enter how much loan you want : ");
				wantedAmount = sc.nextDouble();
				if (wantedAmount > 1000000) {
					System.out.println("More than 1000000 not applicable..!!");
				}
			} else if (cibil >= 700 && cibil < 750) {
				loanAmount = 700000;
				System.out.println("Available Loan : " + loanAmount);
				System.out.println("Enter how much loan you want : ");
				wantedAmount = sc.nextDouble();
				if (wantedAmount > 700000) {
					System.out.println("More than 700000 not applicable..!!");
				}
			} else if (cibil >= 650 && cibil < 700) {
				loanAmount = 500000;
				System.out.println("Available Loan : " + loanAmount);
				System.out.println("Enter how much loan you want : ");
				wantedAmount = sc.nextDouble();
				if (wantedAmount > 500000) {
					System.out.println("More than 500000 not applicable..!!");
				}
			} else if (cibil >= 600 && cibil < 650) {
				loanAmount = 300000;
				System.out.println("Available Loan : " + loanAmount);
				System.out.println("Enter how much loan you want : ");
				wantedAmount = sc.nextDouble();
				if (wantedAmount > 300000) {
					System.out.println("More than 300000 not applicable..!!");
				}
			}
			getLoanAmount();
		}

		else {
			System.out.println("Loan Cancelled.. Thanks for your co-operation..!!");
		}

	}

	void getLoanAmount() {
		System.out.println("Enter how many years you want loan amount : ");
		double years = sc.nextDouble();
		int months = (int) (years * 12);
		double interest = ((wantedAmount / 100) * (roi)) * years;
		double totalAmount = wantedAmount + interest;
		double emi = totalAmount / months;

		allDetails();
		System.out.println("Loan Duration in Years : " + years);
		System.out.println("Total interest for " + wantedAmount + " amount is : " + interest);
		System.out.println("Total Loan Amount : " + totalAmount);
		System.out.println("EMI per month : " + emi + " for " + months + " months..!!");
	}

	void allDetails() {
		System.out.println("\n\n********* Loan Details ************");
		System.out.println("Candidate Name : " + name);
		System.out.println("Candidate Age : " + age);
		System.out.println("Aadhaar Number : " + aadhar);
		System.out.println("PAN Number : " + pan);
		System.out.println("Cibil Score : " + cibil);
		System.out.println("Available ROI : " + roi);
	}
}
