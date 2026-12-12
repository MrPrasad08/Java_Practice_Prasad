package jdbc_Practice.dao;

import java.sql.SQLException;

import jdbc_Practice.model.Director;

abstract public class DirecrtorInterface {
	abstract public void msg();

	abstract public void insertData(Director d) throws ClassNotFoundException, SQLException;
	
	abstract public void getAllData();
}
