package com.codegnan.Controller;

import java.util.List;

import com.codegnan.DTO.Employee;
import com.codegnan.Exceptions.EmployeeNotFoundException;
import com.codegnan.Service.EmployeeService;
import com.codegnan.Service.EmployeeServiceImpl;

public class EmployeeController {

	public static void main(String[] args) {
		EmployeeService service = new EmployeeServiceImpl();
		
		// add employees to the list
           service.addEmployee(new Employee(1,"malli",60000));
           service.addEmployee(new Employee(2,"arjun",60000));
           service.addEmployee(new Employee(3,"neha",60000));
           service.addEmployee(new Employee(4,"manisha",60000));
           service.addEmployee(new Employee(5,"malli",60000));
           
           //get all employees
           System.out.println("All employees");
           System.out.println("=============================");
           List<Employee>employees = service.getAllEmployees();
           for(Employee emp:employees) {
        	   System.out.println(emp);
           }
           
           
           
           //get employee by id
           System.out.println("Get Employee By Id 2:");
           try {
			System.out.println(service.getEmployeeById(2));
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
           
           
           //update employee
           System.out.println("update employee with id:3");
           try {
			Employee updated = service.updateEmployee(new Employee(3,"sai",25000));
			System.out.println("Employee updated"+updated);
		} catch (EmployeeNotFoundException e) {
			
			e.printStackTrace();
		}
           // delete
           System.out.println("delete employee with id 5");
           try {
           service.deleteEmployee(5);
           }catch(EmployeeNotFoundException e) {
        	   e.printStackTrace();
           }
           
           
           //get all employees
           System.out.println("All employees");
           System.out.println("=============================");
           List<Employee>employees1= service.getAllEmployees();
           for(Employee emp:employees1) {
        	   System.out.println(emp);
           }
	}

}
