package inheritance;

class Vehicle {
	void engine() {
		System.out.println("Vehicle class Engine Method..!!");
	}
}

class Car extends Vehicle {
	void engine() {
		System.out.println("Car class Engine Method..!!");
	}
}

class Bike extends Vehicle {
	void engine() {
		System.out.println("Bike class Engine Method..!!");
	}
}

class Van extends Vehicle {
	void engine() {
		System.out.println("Van class Engine Method..!!");
	}
}

public class HierarchicalInherit {

	static void vehicleLife(Vehicle v) {
		v.engine();
	}

	public static void main(String[] args) {
		vehicleLife(new Car());
		vehicleLife(new Bike());
		vehicleLife(new Van());
	}
}
