package files;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		File f1 = new File("C:\\\\My Files\\\\Java FIles\\\\serailization1.txt");
		try (FileInputStream fis = new FileInputStream(f1);
				ObjectInputStream ois = new ObjectInputStream(fis);) {

			Student s = (Student) ois.readObject();

			System.out.println(s.age);
			System.out.println(s.name);
			System.out.println(s.password);
		}

		catch (Exception e) {
			System.out.println(e);
		}
	}

}
