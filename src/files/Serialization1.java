package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable{
	String name = "Prasad";
	String password = "Darling";
	int age = 22;
}

public class Serialization1 {

	public static void main(String[] args) throws IOException {
		File f1 = new File("C:\\My Files\\Java FIles\\serailization1.txt");

		if (!f1.exists()) {
			f1.createNewFile();
		} else {
			System.out.println("File already exists..!!");
		}
		Student s = new Student();

		try (FileOutputStream fos = new FileOutputStream(f1); ObjectOutputStream oos = new ObjectOutputStream(fos);) {
			oos.writeObject(s);
			System.out.println("Successfull...!!");
		}

		catch (Exception e) {
			System.out.println(e);
		}

	}

}
