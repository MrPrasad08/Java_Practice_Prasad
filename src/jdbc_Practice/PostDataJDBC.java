package jdbc_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PostDataJDBC {
	public static void main(String[] args) {
		System.out.println("Main method started...!!");
		try {
			// 1--
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2--
			String url = "jdbc:mysql://localhost:3306/vcube";
			String userName = "root";
			String password = "prasad0708";

			Connection con = DriverManager.getConnection(url, userName, password);

			// 3--
			String sql = "insert into director values(?, ?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, 5);
			st.setString(2, "Prasad");
			st.setInt(3, 2);
			int n = st.executeUpdate();
			if (n > 0) {
				System.out.println(n + " rows effected...!!");
			}
			// 4--
		} catch (Exception e) {
			System.out.println("Error");
		}
	}
}
