package com.ems.service.employeeService;

import com.ems.model.Employee;

import java.util.List;

public interface EmployeeServiceInterface {
       boolean buildTable(int numberOfEntries);
       boolean InsertNewEntry(Employee employee);
       boolean deleteEntry();
       Employee searchRecord();
}
