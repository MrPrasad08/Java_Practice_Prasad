package oops;

class Shape {

	void area() {
		System.out.println("Parent Class Area Method..!!");
	}
}

class Circle extends Shape {
	double radius;

	Circle(double radius) {
		this.radius = radius;
	}

	void area() {
		double a = Math.PI * radius * radius;
		System.out.println("Area of the Circle : " + a);
	}
}

public class Rectangle extends Shape {
	double length;
	double width;

	Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}

	void area() {
		super.area();
		double a = length * width;
		System.out.println("Area of the Rectangle : " + a);
	}

	public static void main(String[] args) {
		Rectangle r = new Rectangle(10, 20);
		r.area();
	}
}

