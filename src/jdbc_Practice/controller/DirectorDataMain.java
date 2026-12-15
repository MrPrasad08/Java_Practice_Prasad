package jdbc_Practice.controller;

import java.sql.SQLException;

import jdbc_Practice.dao.DirecrtorInterface;
import jdbc_Practice.dao.DirectorInterfaceImpl;
import jdbc_Practice.model.Director;

public class DirectorDataMain {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		DirecrtorInterface d1 = new DirectorInterfaceImpl();
		Director d = new Director();
		
		d.setDirId(6);
		d.setDrName("Durga");
		d.setExperience(10);
		
		d1.msg();
		d1.insertData(d);
	}
}
