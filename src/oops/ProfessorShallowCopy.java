package oops;

class Address {
	String city;
	int pincode;
	
	Address(String city, int pincode){
		this.city = city;
		this.pincode = pincode;
	}
}

class Professor implements Cloneable{
	String pName;
	int age;
	String subject;
	String branch;
	Address add;
	Professor(String pName, int age, String subject, String branch, Address a) {
		this.pName = pName;
		this.age = age;
		this.subject = subject;
		this.branch = branch;
		this.add = a;
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
}

public class ProfessorShallowCopy {
	public static void main(String[] args) throws CloneNotSupportedException {
		Address a1 = new Address("HYD", 534222);
		Professor p1 = new Professor("Prasad", 21, "Java", "CSE", a1);
		System.out.println("****** Professor - 1 *******\n");
		System.out.println("Name : " + p1.pName);
		System.out.println("Age : " + p1.age);
		System.out.println("Subject : " + p1.subject);
		System.out.println("Branch : " + p1.branch);
		System.out.println("City : "+p1.add.city);
		System.out.println("Pin Code : "+p1.add.pincode);
		
		System.out.println("\n********* Professor - 2 ************");
		Professor p2 = (Professor) p1.clone();
		p2.add.city ="VJY";
//		System.out.println("Name : " + p2.pName);
//		System.out.println("Age : " + p2.age);
//		System.out.println("Subject : " + p2.subject);
//		System.out.println("Branch : " + p2.branch);
		System.out.println("City : "+p2.add.city);
		System.out.println("Pin Code : "+p2.add.pincode);
		
		System.out.println("City : "+p1.add.city);
	}
}
