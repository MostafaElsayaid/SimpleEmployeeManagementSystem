package com.ems.service.employeeService;

import com.ems.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmployeeServiceImpl implements EmployeeServiceInterface{
    private Connection con ;
    private Scanner scanner;
    public EmployeeServiceImpl(Connection con) {
        this.con = con;
    }

    @Override
    public boolean buildTable(int numberOfEntries) {
         scanner = new Scanner(System.in);
         try {
             for (int i = 0 ; i<=numberOfEntries;i++){
                 Employee employee =new Employee();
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
                 InsertNewEntry(employee);
             }
             return true;
         } catch (Exception e) {
             e.getStackTrace();
         }
        return false;
    }

    @Override
    public boolean InsertNewEntry(Employee employee) {
        try {

            String sqlQuery = "INSERT INTO EMPLOYEE (employeeID,name,Designation,expereience,age) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sqlQuery);
            ps.setInt(1,employee.getEmployeeID());
            ps.setString(2,employee.getName());
            ps.setString(3,employee.getDesignation());
            ps.setInt(4,employee.getExp());
            ps.setInt(5,employee.getAge());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error while inserting entry");
            e.getStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteEntry() {
        return false;
    }

    @Override
    public Employee searchRecord() {
        return null;
    }
}
