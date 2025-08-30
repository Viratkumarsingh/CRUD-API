package com.example.employee_crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_crud.model.Employee;
import com.example.employee_crud.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
    private EmployeeRepository employeeRepository;	
	
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
	
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
		}
	
	public Optional<Employee> getEmployeeById(Long id){
		return employeeRepository.findById(id);
	}
	
	
	
	public Employee updateEmployee(Long id, Employee employeeDetails) {
		
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
		
		employee.setName(employeeDetails.getName());
		employee.setDepartment(employeeDetails.getDepartment());
		employee.setSalary(employeeDetails.getSalary());
		
		return employeeRepository.save(employee);
	}
	
	
	
	 public void deleteEmployee(Long id) {
		 Employee employee = employeeRepository.findById(id)
		 .orElseThrow(()-> new RuntimeException("Employee not found"));
		 employeeRepository.delete(employee);
		 }
	 
	 public void deleteAllEmployees() {
		 employeeRepository.deleteAll();
		 }
		 public List<Employee> getEmployeesByDepartment(String department)
		 {
		return employeeRepository.findByDepartment(department);
		 }
		 
		 public List<Employee> getEmployeesWithSalaryAbove(Double salary) {
			 return employeeRepository.findBySalaryGreaterThan(salary);
			 }
	 
	 
}
