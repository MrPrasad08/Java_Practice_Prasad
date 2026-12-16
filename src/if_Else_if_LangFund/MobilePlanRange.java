package if_Else_if_LangFund;

import java.util.Scanner;

public class MobilePlanRange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("*********** Mobile Data Plan Usage ***********\n");
		System.out.println("Enter your name : ");
		String name = sc.nextLine();
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		System.out.println("Enter your data range per day : ");
		String data = sc.nextLine();
		if (data.equalsIgnoreCase("1GB")) {
			System.out.println("Data Price : 199 per month");
		} else if (data.equalsIgnoreCase("2GB")) {
			System.out.println("Data Price : 299 per month");
		} else if (data.equalsIgnoreCase("2.5GB")) {
			System.out.println("Data Price : 399 per month");
		} else if (data.equalsIgnoreCase("3GB")) {
			System.out.println("Data Price : 599 per month");
		} else if (data.equalsIgnoreCase("1.5GB")) {
			System.out.println("Data Price : 299 per month");
		} else if (data.equalsIgnoreCase("6GB")) {
			System.out.println("Data Price : 799 per month");
		} else if (data.equalsIgnoreCase("3.5GB")) {
			System.out.println("Data Price : 499 per month");
		} else if (data.equalsIgnoreCase("5GB")) {
			System.out.println("Data Price : 399 per month");
		} else {
			System.out.println("Plan sarriga enter cheyya raa babu !!!");
		}
		
		sc.close();
	}
}
