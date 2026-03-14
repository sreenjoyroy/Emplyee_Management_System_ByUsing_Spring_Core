package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DataBaseOperations {
	@Autowired
	DataBaseConnections connections;
	
	@Autowired
	@Qualifier("scannerBeans")
	Scanner scanner;
	
	public void insertEmployeeDetails1() {
		Connection connect = connections.mySqlConnections();
	    System.out.println("Connection Established");
		try {
			scanner.nextLine();
			System.out.println("Enter the employee name:");
			String name = scanner.nextLine();
			System.out.println("Enter the employee Salary:");
			double salary = scanner.nextDouble();
			System.out.println("Enter the employee department number:");
			int Dept_no = scanner.nextInt();
			String statementString = "Insert into emp_det(name,salary,dept_no) values(?,?,?)";
			PreparedStatement statement = connect.prepareStatement(statementString);
			statement.setString(1, name);
			statement.setDouble(2, salary);
			statement.setInt(3, Dept_no);
			int rows = statement.executeUpdate();
			if(rows>0) {
				System.out.println(rows+" Row(s) affected.");
			}else {
				System.out.println("Insertion failed");
			}
		}catch(NullPointerException | SQLException e) {
			e.printStackTrace();
		}
	}
		
	public void getEmployeeDetails() {
		Connection connect = connections.mySqlConnections();
	    System.out.println("Connection Established");
		try {
			String statementString = "Select * from emp_det";
			PreparedStatement statement = connect.prepareStatement(statementString);
			ResultSet result = statement.executeQuery();
			while(result.next()) {
				int id = result.getInt(1);
				String name = result.getString(2);
				double salary = result.getDouble(3);
				int dept_no = result.getInt(4);
				System.out.println("ID : "+id+"\nName : "+name+"\nSalary : "+salary+"\nDepartment Number : "+dept_no+"\n");
			}
		}catch(NullPointerException | SQLException e) {
			e.printStackTrace();
		}
	}
			
		public void getEmployeeDetailsbyID() {
			Connection connect = connections.mySqlConnections();  // create here
		    System.out.println("Connection Established");
			try {
				System.out.println("Enter the employee ID:");
				int id = scanner.nextInt();
				String statementString = "Select * from emp_det where id = ?";
				PreparedStatement statement = connect.prepareStatement(statementString);
				statement.setInt(1, id);
				ResultSet result = statement.executeQuery();
				while(result.next()) {
					int id1 = result.getInt(1);
					String name = result.getString(2);
					double salary = result.getDouble(3);
					int dept_no = result.getInt(4);
					System.out.println("ID : "+id+"\nName : "+name+"\nSalary : "+salary+"\nDepartment Number : "+dept_no);
				}
			}catch(NullPointerException | SQLException e) {
				e.printStackTrace();
			}
		}
				
		public void updateSalaryUsingDeptNo() {
			Connection connect = connections.mySqlConnections();
		    System.out.println("Connection Established");
			try {
				System.out.println("Enter the employee Salary:");
				double salary = scanner.nextDouble();
				System.out.println("Enter the employee department number:");
				int Dept_no = scanner.nextInt();
				String statementString = "Update emp_det set salary = ? where dept_no = ? ";
				PreparedStatement statement = connect.prepareStatement(statementString);
				statement.setDouble(1, salary);
				statement.setInt(2, Dept_no);
				int rows = statement.executeUpdate();
				if(rows>0) {
					System.out.println(rows+" Row(s) affected.");
				}else {
					System.out.println("Updation failed");
				}
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}
					
	public void deleteEmployeeUsingId() {
		Connection connect = connections.mySqlConnections(); 
	    System.out.println("Connection Established");
		try {
			System.out.println("Enter the employee ID:");
			int id = scanner.nextInt();
			String statementString = "Delete from emp_det where id = ?";
			PreparedStatement statement = connect.prepareStatement(statementString);
			statement.setInt(1, id);
			int rows = statement.executeUpdate();
			if(rows>0) {
				System.out.println(rows+" Row(s) affected.");
			}else {
				System.out.println("Deletion failed");
			}
		}catch(NullPointerException | SQLException e) {
			e.printStackTrace();
		}
	}
}
	


