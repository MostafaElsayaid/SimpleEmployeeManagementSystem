package com.ems.controller;

import com.ems.model.Employee;
import com.ems.service.employeeService.EmployeeServiceImpl;
import com.ems.service.employeeService.EmployeeServiceInterface;

import java.sql.Connection;
import java.util.Scanner;

public class EmployeeController {
    private int chosenService ;
    private Connection connection;
    private Scanner scanner ;

    public EmployeeController(int chosenService, Connection connection) {
        this.chosenService = chosenService;
        this.connection = connection;
    }
    public void startEmployeeController(){
        switch (chosenService){
            case 1 :
            {
                buildTable();
                break;
            }
            case 2 :
            {
                insertNewEntry();
                break;
            }
            case 3:
            {
                deleteEntry();
                break;
            }
            case 4 :
            {
                searchRecord();
                break;
            }

        }
    }
    private void buildTable(){
        int max = 20;
        System.out.println("Build The Table\n");
        System.out.println("Maximum Entries can be " + max);
        scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        if (num > max){
            System.out.println("Maximum number of Entries are 20");
            num = 20;
        }
        System.out.println("Enter the following data:");
        EmployeeServiceInterface es = new EmployeeServiceImpl(connection);
        if (es.buildTable(num)) System.out.println("Table built successfully");
        else System.out.println("Failed to build the table");
    }
    private void insertNewEntry(){
        try {
            scanner = new Scanner(System.in);
            Employee employee = new Employee();
            System.out.print("Enter the information " + "of the Employee");
            System.out.print("Name ");
            employee.setName(scanner.next());
            System.out.print("Employee ID ");
            employee.setEmployeeID(scanner.nextInt());
            System.out.print("Designation ");
            employee.setDesignation(scanner.next());
            System.out.print("Experience ");
            employee.setExp(scanner.nextInt());
            System.out.print("Age ");
            employee.setAge(scanner.nextInt());
            EmployeeServiceInterface es = new EmployeeServiceImpl(connection);
            if(es.InsertNewEntry(employee)){
                System.out.println("Employee inserted successfully");
            }else {
                System.out.println("Error while inserting Employee");
            }
        } catch (Exception e) {
            e.getStackTrace();
        }


    }
    private void deleteEntry(){
        System.out.println("Delete Entery");
    }
    private void searchRecord(){
        System.out.println("Search Record");
    }
}


