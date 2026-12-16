package loanManagementApplication_oops;

public class PersonalLoan extends Loan {

	static void start() {
		PersonalLoan p1 = new PersonalLoan();
		System.out.println("Personal Loan Application...!!\n");

		p1.getPersonDetails();
		Double salary = p1.getSalary();
		int cibil = p1.getCibilScore();

		if (salary > 50000 && (cibil >= 300 && cibil < 900)) {
			System.out.println("Good..!! Let's start the remainig process.");

			if (p1.isAadhaarValid() && p1.isPanValid()) {
				System.out.println("You are eligible for the loan");
				System.out.println("Rate of Interest per Annum : " + p1.getROI());
				p1.loanDetails();

			} else {
				System.out.println("Please check the entered details..!!");
			}

		} else {
			System.out.println("You are not eligible for the loan");
		}
	}

}
