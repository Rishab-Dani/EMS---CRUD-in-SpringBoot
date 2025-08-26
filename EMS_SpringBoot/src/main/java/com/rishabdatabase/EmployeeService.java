package com.rishabdatabase;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	private EmployeeInterface repository;
	public EmployeeService(EmployeeInterface repository) {
		this.repository = repository;
	}
	
	//Getting All Employees
	public List<Employee> getAllEmployee(){
		return repository.findAll();
	}
	
	//Getting Specific Employee
	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	//Adding an Employee
	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}
	
	//Delete an Employee
	public void deleteEmployee(Long id) {
		repository.deleteById(id);
	}
}

