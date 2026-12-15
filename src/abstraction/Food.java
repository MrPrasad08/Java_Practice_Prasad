package abstraction;

import java.util.Scanner;

abstract class FoodOrder {
	abstract public void calculateBill();

	abstract public void prepareOrder();
}

class PizzaOrder extends FoodOrder {
	Scanner sc = new Scanner(System.in);

	@Override
	public void calculateBill() {
		System.out.println("Pizza Class Calcuate Bill method..!!");

		System.out.println("Enter how many pizza's : ");
		int count = sc.nextInt();
		System.out.println("Enter each prize price : ");
		double price = sc.nextDouble();
		double bill = count * price;
		System.out.println("Total Bill : " + bill);
		System.out.println("Do you want it..?? (y/n) ");
		String ch = sc.next().toUpperCase();
		if (ch.equals("Y")) {
			prepareOrder();
		} else {
			System.out.println("Thank You...!!");
		}

	}

	@Override
	public void prepareOrder() {
		System.out.println("Your Order confirmed...!!");
		System.out.println("Please wait some time..!!");
	}
}

class BurgerOrder extends FoodOrder {
	@Override
	public void calculateBill() {

	}

	@Override
	public void prepareOrder() {

	}
}

class BiryaniOrder extends FoodOrder {
	@Override
	public void calculateBill() {

	}

	@Override
	public void prepareOrder() {

	}
}

public class Food {
	void main(String[] args) {
		FoodOrder obj = new PizzaOrder();
		obj.calculateBill();
	}
}
