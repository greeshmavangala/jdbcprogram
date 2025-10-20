package com.codegnan.jdbcprogram;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class MultiRecUpdate {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
	static final String userName="root";
	static final String password="root";
	
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter no of records to be updated");
				int multipleRecord=sc.nextInt();
				
				for(int i=0;i<multipleRecord;i++) {
					System.out.println( "Enter the eno for " +(i+1)+ " to be Updated");
					int eno=sc.nextInt();
					System.out.println("Enter the updated ename for " +eno+ ":");
					String ename=sc.next();
					
				
				String Update="Update employee set ename='"+ename+"' where eno="+eno+" ";
				int rowsAffected=statement.executeUpdate(Update);
				
				if(rowsAffected==1) {
					System.out.println("Updated records" +(i+1)+" succesfully");
				}else {
					System.out.println("Update operation failed");
				}
				}
				}catch(SQLException e) {
					e.printStackTrace();
				}

	}
}
