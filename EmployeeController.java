package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.EmployeeService;
import com.example.demo.entity.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@GetMapping
	public Employee getEmployee() {
		 return new Employee(1, "Sai",50000);
	}
	@GetMapping("/{id}")
	public String getEmloyee(@PathVariable int id) {
		return "Employee id="+id;
	}
	@GetMapping("/find")
	public String findEmployee(@RequestParam int id,@RequestParam String name) {
		return "id="+id+"name="+name;
		
	}
	
	@Autowired
	private EmployeeService service;

	@GetMapping("/message")
	public String getMessage() {

	    return service.getMessage();
	}
	@PostMapping
	public Employee saveEmployee(
	        @RequestBody Employee employee) {

	    System.out.println("hello");
	    System.out.println("i am");

	    return employee;
	}
	@PostMapping("/test")
	public String test(@RequestBody Employee employee) {

	    System.out.println(employee.getId());
	    System.out.println(employee.getName());
	    System.out.println(employee.getSalary());

	    return "Success";
	}
	
}

