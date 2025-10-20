package com.codegnan.jdbcprogram;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateRecEndUser {
    static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs30_32";
    static final String userName="root";
    static final String password="root";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter employee number to update:");
        int eno = scanner.nextInt();
        scanner.nextLine();                   
        System.out.println("Enter new employee name:");
        String newName = scanner.nextLine();
        scanner.close();

        try(Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);){
            Statement statement=connection.createStatement();
            String Update="update employee set ename='" + newName + "' where eno=" + eno;
            int rowsAffected=statement.executeUpdate(Update);
            if(rowsAffected==1) {
                System.out.println("record updated successfully");
            }else {
                System.out.println("Update operation failed");
            }
        }catch(SQLException e) {
            e.printStackTrace();
        }
    }
}