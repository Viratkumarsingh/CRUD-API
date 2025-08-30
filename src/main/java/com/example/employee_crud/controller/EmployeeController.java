package com.example.employee_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.employee_crud.model.Employee;
import com.example.employee_crud.service.EmployeeService;
//we have to avoid @RestController as it render the data to Json(Postman) kioki isme
//@ResponseBody alredy include hota hai . and if apply on class it will apply to every methods
//@Controller will render the data to the html pages 
@Controller
@RequestMapping("/api/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping
	@ResponseBody
	 public Employee createEmployee(@RequestBody Employee employee) {
		 return employeeService.createEmployee(employee);
		 }

	
	 @GetMapping
	 @ResponseBody
	 public List<Employee> getAllEmployees() {
	 return employeeService.getAllEmployees();
	 }
	 
	 @GetMapping("/{id}")
	 @ResponseBody
	 public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
	 
	 return employeeService.getEmployeeById(id)
	 .map(ResponseEntity::ok)
	 .orElse(ResponseEntity.notFound().build());
	 }
	 
	 @PutMapping("/{id}")
	 @ResponseBody
	 public ResponseEntity<Employee> updateEntity(@PathVariable
			 Long id, @RequestBody Employee employeeDetails) {
		 
		 Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
		 return ResponseEntity.ok(updatedEmployee);
		 
	 }
	 
	 @DeleteMapping("/{id}")
	 @ResponseBody
	 public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
		 employeeService.deleteEmployee(id);
		 return ResponseEntity.ok().build();
	 }
	 
	 @GetMapping("/department/{department}")
	 @ResponseBody
	 public List<Employee> getEmployeesByDepartment(@PathVariable String department){
		 return employeeService.getEmployeesByDepartment(department);
	 }
	 
	 
	 @GetMapping("/salary-above/{salary}")
	 @ResponseBody
	 public List<Employee> getEmployeesAboveSalary(@PathVariable Double
	 salary) {
	 return employeeService.getEmployeesWithSalaryAbove(salary);
	 }
	 
	 //Added to test Endpoint
//	 @GetMapping("/test")
//	 public String testApi() {
//	     return "Employee API is working!";
//	 }
	 
	 // ====THymleaf GUI Endpoints (Additional Chnages) ====
	 
	 
	 @GetMapping("/ui") // Endpoint for the employee list page
	    public String listEmployeesUI(Model model) {
	        model.addAttribute("employees", employeeService.getAllEmployees());
	        return "employees/list"; // Thymeleaf template for listing employees
	    }

	    @GetMapping("/ui/new") // Endpoint for the add employee form
	    public String showEmployeeFormUI(Model model) {
	        model.addAttribute("employee", new Employee());
	        return "employees/form"; // Thymeleaf template for the employee form
	    }

	    @PostMapping("/ui/save") // Endpoint to save an employee
	    public String saveEmployeeUI(@ModelAttribute Employee employee) {
	        employeeService.createEmployee(employee);
	        return "redirect:/api/employees/ui"; // Redirect to the employee list page
	    }

	    @GetMapping("/ui/edit/{id}") // Endpoint for the edit employee form
	    public String editEmployeeUI(@PathVariable Long id, Model model) {
	        Employee employee = employeeService.getEmployeeById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));
	        model.addAttribute("employee", employee);
	        return "employees/form"; // Thymeleaf template for the employee form
	    }

	    @GetMapping("/ui/delete/{id}") // Endpoint to delete an employee
	    public String deleteEmployeeUI(@PathVariable Long id) {
	        employeeService.deleteEmployee(id);
	        return "redirect:/api/employees/ui"; // Redirect to the employee list page
	    }


}
