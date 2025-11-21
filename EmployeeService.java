package com.codegnan.Service;

import java.util.List;

import com.codegnan.DTO.Employee;
import com.codegnan.Exceptions.EmployeeNotFoundException;

public interface EmployeeService {
	
public void addEmployee(Employee employee);

public List<Employee>getAllEmployees();

public Employee getEmployeeById(int id)throws EmployeeNotFoundException;

public Employee updateEmployee(Employee employee)throws EmployeeNotFoundException;

public void deleteEmployee(int id)throws EmployeeNotFoundException;
}
