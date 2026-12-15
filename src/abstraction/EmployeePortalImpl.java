package abstraction;

import java.util.Scanner;

abstract public class EmployeePortalImpl implements EmployeePortal {
	Scanner sc = new Scanner(System.in);

	@Override
	public void addEmp() {
		System.out.println("Add Employee........!!");
		System.out.println("Enter emplopyee name : ");
		String name = sc.nextLine();
		System.out.println("Enter employee email : ");
		String email = sc.nextLine();
		System.out.println("Enter employee phone : ");
		long phone = sc.nextLong();
	}

	@Override
	public void deleteEmp() {
		// TODO Auto-generated method stub

	}

	@Override
	public void checkSal() {
		// TODO Auto-generated method stub

	}

	@Override
	public void grantPromotion() {
		// TODO Auto-generated method stub

	}

}
