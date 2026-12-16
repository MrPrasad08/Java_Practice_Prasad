package nested_If_Lang_Fund;

import java.util.Scanner;

public class OnlineVotingSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("*********** Online Voting System ****************\n");

		System.out.println("Enter your name : ");
		String name = sc.nextLine();
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("Superbb !! you are eligible...........");

			System.out.println("Enter your gender : ");
			String gender = sc.next();

			if (gender.equalsIgnoreCase("m") || gender.equalsIgnoreCase("f")) {
				System.out.println("Okayy........");
				System.out.println("Enter your VoterID : ");

				Long voteID = sc.nextLong();

				if (voteID instanceof Long) {
					System.out.println("Enter option who you want to vote : ");
					System.out.println("\n1.Sai CT \n2.Prashnath LB \n3.Mr Prasad \n4.Durga \n5.None");

					int option = sc.nextInt();
					switch (option) {
					case 1:
						System.out.println("Vote is Done for SaiCT");
						System.out.println("Thanks For Vote !!!");
						break;

					case 2:
						System.out.println("Vote is Captured for Prashnath LB");
						System.out.println("Thanks For Vote !!!");
						break;

					case 3:
						System.out.println("Vote is Successfull for Mr Prasad");
						System.out.println("Thanks For Vote !!!");
						break;

					case 4:
						System.out.println("Vote is Done!! for Durga");
						System.out.println("Thanks For Vote !!!");
						break;

					case 5:
						System.out.println("Evadiki vote veyyaka pothey enduku raa nv inka bokka gaa !!");
						System.out.println("Thanks For Vote !!!");
						break;

					default:
						System.out.println("Babu banagarm sarigga chusi vote veyyii....!!");
						System.out.println("Thanks for Voting To NOTA");
						break;
					}
				} else {
					System.out.println("Invalid........ Voter ID !!");
				}

			} else {
				System.out.println("Invalid Gender....... Not eligible.......");
			}
		} else {
			System.out.println("Sorry !! Gudha bachha.......... You are not eligible !!");
		}
		sc.close();
	}
}
