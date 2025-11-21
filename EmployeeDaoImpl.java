package com.codegnan.DAO;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.DTO.Employee;
import com.codegnan.Exceptions.EmployeeNotFoundException;

public class EmployeeDaoImpl implements EmployeeDao {
	List<Employee> employeeList = new ArrayList<>();

	public void save(Employee employee) {
		employeeList.add(employee);
		
	}

	@Override
	public List<Employee> findAll() {
		
		return employeeList;
	}

	@Override
	public Employee findById(int id) throws EmployeeNotFoundException {
		for(Employee e:employeeList) {
			if(e.getId()==id) {
				return e;
			}
		}
		throw new EmployeeNotFoundException("Employee with Id:"+id+"not found");
		
	}

	@Override
	public Employee update(Employee employee) throws EmployeeNotFoundException {
		for(int i=0;i<employeeList.size();i++) {
			if(employeeList.get(i).getId()==employee.getId()) {
				employeeList.set(i, employee);
				return employee;
			}
		}
		throw new EmployeeNotFoundException("Employee with Id:"+employee.getId()+"not found");
	}

	@Override
	public void deleteById(int id) throws EmployeeNotFoundException {
		boolean found= false;//assume that no record fpound that id
		for(int i=0;i<employeeList.size();i++) {
			if(employeeList.get(i).getId()==id) {
				employeeList.remove(i);
				found= true;
				//System.out.println("Employee With Id: "+id+" Deleted");
				break;
			}
		}
		if(!found) {
			throw new EmployeeNotFoundException("Employee with Id:"+id+"cannot found id"
					+ "");
		}
		
	}

}
