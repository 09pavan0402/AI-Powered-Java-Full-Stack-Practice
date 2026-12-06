package com.flm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@GetMapping("/save")
	public String saveEmployee() {
		jdbcTemplate.update("Insert into employees values(?,?,?)", 6, "mahesh", 30000);
		return "Saved Empoyee";
	}
}
