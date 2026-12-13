package files;

import java.io.File;

public class CountFiles {
	public static void main(String[] args) {
		File f = new File("C:\\My Files\\akanksha");
		String[] n = f.list();
		int count = 0;
		
		for(String a : n) {
			System.out.println(a);
			count++;
		}
		
		System.out.println(count);
	}
}
