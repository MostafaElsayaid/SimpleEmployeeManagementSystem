package com.ems.model;

public class Employee {
    private int employeeID;
    private String name;
    private String Designation;
    private int exp;
    private int age;

    public Employee() {
    }

    public Employee(int employeeID, String name, String designation, int exp, int age) {
        this.employeeID = employeeID;
        this.name = name;
        Designation = designation;
        this.exp = exp;
        this.age = age;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String designation) {
        Designation = designation;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeID=" + employeeID +
                ", name='" + name + '\'' +
                ", Designation='" + Designation + '\'' +
                ", exp=" + exp +
                ", age=" + age +
                '}';
    }
}
