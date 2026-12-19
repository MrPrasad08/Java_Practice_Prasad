package oops;

public class StudentDetailsData {
	public static void main(String[] args) {
		StudentDetails s1 = new StudentDetails();
		
		s1.setAge(21);
		s1.setName("Prasad");
		s1.setEmail("durga@gmail.com");
		System.out.println(s1.getAge());
		System.out.println(s1.getName());
		System.out.println(s1.getEmail());
	}
}
