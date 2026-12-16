package inheritance;

class Animal {
	void makeSound() {
		System.out.println("Animal Sound...!!");
	}
}

class Dog extends Animal {
	void makeSound() {
		System.out.println("Dog Sound.. Bow Bow !!");
	}
}

class Cat extends Animal {
	void makeSound() {
		System.out.println("Cat Sound... Meow Meow !!");
	}
}

class Cow extends Animal {
	void makeSound() {
		System.out.println("Cow Sound.. Ambaa Amba !!");
	}
}

public class Main {
	public static void main(String[] args) {
		Animal a;
		a = new Dog();
		a.makeSound();

		a = new Cat();
		a.makeSound();

	}
}
