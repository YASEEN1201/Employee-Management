package com.codegnan.Service;

import java.util.List;

import com.codegnan.DAO.EmployeeDao;
import com.codegnan.DAO.EmployeeDaoImpl;
import com.codegnan.DTO.Employee;
import com.codegnan.Exceptions.EmployeeNotFoundException;

public class EmployeeServiceImpl implements EmployeeService{
	EmployeeDao  employeeDao = new EmployeeDaoImpl();

	@Override
	public void addEmployee(Employee employee) {
		employeeDao.save(employee);
		System.out.println("employees added"+employee);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeDao.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return employeeDao.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return employeeDao.update(employee);
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		employeeDao.deleteById(id);
		
	}

}
