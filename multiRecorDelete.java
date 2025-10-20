package com.codegnan.jdbcprogram;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class multiRecorDelete {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";
	
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter no of records to be deleted");
				int multipleRecord=sc.nextInt();
				
				for(int i=0;i<multipleRecord;i++) {
					System.out.println( "enter the eno for" +(i+1)+ "to be deleted");
					int eno=sc.nextInt();
					
				
				String Delete="delete from employee where eno="+eno+" ";
				int rowsAffected=statement.executeUpdate(Delete);
				
				if(rowsAffected==1) {
					System.out.println("Deleted records" +(i+1)+" succesfully");
				}else {
					System.out.println("Delete operation failed");
				}
				}
				}catch(SQLException e) {
					e.printStackTrace();
				}

	}
}
