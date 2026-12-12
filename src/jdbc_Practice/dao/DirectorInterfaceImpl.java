package jdbc_Practice.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jdbc_Practice.model.Director;

public class DirectorInterfaceImpl extends DirecrtorInterface {

	@Override
	public void msg() {
		System.out.println("Welcome to the Director Class tabel...!!");
	}

	@Override
	public void insertData(Director d) throws ClassNotFoundException, SQLException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/vcube";
			String userName = "root";
			String password = "prasad0708";
			Connection con = DriverManager.getConnection(url, userName, password);

			String sql = "insert into director values(?, ?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, d.getDirId());
			st.setString(2, d.getDrName());
			st.setInt(3, d.getExperience());

			int n = st.executeUpdate();
			if (n > 0) {
				System.out.println(n + " row effected...!!");
			}
		} catch (Exception e) {
			System.out.println("Error" + e);
		}

	}

	@Override
	public void getAllData() {
		
	}

}
