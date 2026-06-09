package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
private Integer id;
private String name;
private double salary;
 public Employee(){
	
}
public Employee(Integer id, String name, double salary) {
	super();
	this.id = id;
	this.name = name;
	this.salary = salary;
}

public Integer getId() {
	return id;
}
public String getName() {
	return name;
}
public double getSalary() {
	return salary;
}

public void setId(Integer  id) {
	this.id = id;
}

public void setName(String name) {
	this.name = name;
}

public void setSalary(double salary) {
	this.salary = salary;
}


}
