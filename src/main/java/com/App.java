package com;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(DataBaseConnections.class);

        DataBaseOperations operations = context.getBean(DataBaseOperations.class);
        Scanner scanner = context.getBean("scannerBeans", Scanner.class);

        int choice;

        do {
            System.out.println("\n===== Employee Database Menu =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Display Employee By ID");
            System.out.println("4. Update Salary Using Dept No");
            System.out.println("5. Delete Employee Using ID");
            System.out.println("6. Exit");
            System.out.println("Enter your choice:");

            choice = scanner.nextInt();

            switch (choice) {

            case 1:
                operations.insertEmployeeDetails1();
                break;

            case 2:
                operations.getEmployeeDetails();
                break;

            case 3:
                operations.getEmployeeDetailsbyID();
                break;

            case 4:
                operations.updateSalaryUsingDeptNo();
                break;

            case 5:
                operations.deleteEmployeeUsingId();
                break;

            case 6:
                System.out.println("Exiting Application...");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

    }
}