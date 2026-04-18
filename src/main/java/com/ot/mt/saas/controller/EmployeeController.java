package com.ot.mt.saas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.ot.mt.saas.service.EmployeeService;
import com.ot.mt.saas.vo.Employee;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping(value = "/getAll")
	public List<Employee> getAll(){
		return employeeService.getAll();
	}

}
