package files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileCreation {

	public static void main(String[] args) throws IOException {
		File f1 = new File("C:\\My Files\\Java FIles\\example.txt");

		if (!f1.exists()) {
			f1.createNewFile();
			System.out.println("File created successfully..!!");
		} else {
			System.out.println("File already exists..!");
		}
		
		FileReader fr = new FileReader(f1);
		
//		int i = fr.read();
//		while(i != -1) {
//			System.out.print((char)i);
//			i = fr.read();
//		}
//		
//		System.out.println("\n\nFile Reader Completed...!!\n\n");
		
//		BufferedReader br = new BufferedReader(fr);
//		String line = br.readLine();
//		
//		while(line != null) {
//			System.out.println(line);
//			line = br.readLine();
//		}
		
		FileWriter fw = new FileWriter(f1);
		fw.write("Java is Simple");
		fw.write("heyy");
		fw.flush();
		
		PrintWriter pw = new PrintWriter(f1);
		pw.println("Heyy darling");
		pw.println("How are youu...!!");
		pw.flush();
	}

}
