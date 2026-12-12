package jdbc_Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDataBase {

	public static void main(String[] args) {
		try {
			// 1 --
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 2 --
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vcube", "root", "prasad0708");
			System.out.println("Data base Connection");
			
			// 3 --
			Statement st = con.createStatement();
			String sql = "select * from dept";
			// 4 --
			ResultSet rs = st.executeQuery(sql);

			while (rs.next()) {
				int id = rs.getInt("deptno");
				String name = rs.getString("dname");
				String location = rs.getString("loc");
				System.out.println(id + " : " + name + " : " + location);
			}

			con.close();
			st.close();
			rs.close();
		} catch (Exception e) {
			System.out.println("Error");
			System.out.println(e.getStackTrace());
		}

	}

}
