package com.codegnan.jdbcprogram;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class update1record {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";

	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
		Statement statement=connection.createStatement()){
			String Update="update employee set ename='Anusha' where eno=444";
			int rowsAffected=statement.executeUpdate(Update);
			if(rowsAffected==1) {
				System.out.println("record updated succesfully");
			}else {
				System.out.println("Update operation failed");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		

	}

}
