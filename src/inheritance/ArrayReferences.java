package inheritance;

abstract class Employee {
	abstract void msg();
}

class StoreManager extends Employee {
	@Override
	void msg() {
		System.out.println("Store Manager....!!");
	}
}

class Developer extends Employee {
	void msg() {
		System.out.println("Developer ....!!");
	}
}

class Tester extends Employee {
	void msg() {
		System.out.println("Tester....!!");
	}
}

public class ArrayReferences {
	public static void main(String[] args) {

		Employee[] arr = new Employee[3];
		arr[0] = new StoreManager();
		arr[1] = new Developer();
		arr[2] = new Tester();

		for(int i=0; i<arr.length; i++) {
			arr[i].msg();
		}
	}
}
