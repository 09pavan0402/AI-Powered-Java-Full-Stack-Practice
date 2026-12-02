package com;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class Test {
	public static void main(String[] args) {
		ApplicationContext	container=new AnnotationConfigApplicationContext(Configs.class);
		JdbcTemplate templet = container.getBean("jdbcTemplate", JdbcTemplate.class);
		List<Employee> employees=templet.query("select * from Employees", new RowMapper<Employee>() {
			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				return new Employee(rs.getInt(1),rs.getString(2),rs.getInt(3));
			}
		});
		System.out.println(employees);
	} 
	private static void selectOne(JdbcTemplate templet) {
		Employee employee=templet.queryForObject("select * from Employees where id=1", new RowMapper<Employee>() {
			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				
				return new Employee(rs.getInt(1),rs.getString(2),rs.getInt(3));
			}
		});
		System.out.println(employee);
	}
	private static void dmlOperations(JdbcTemplate templet) {
//		templet.update("insert into employees values(?,?,?)", 1, "pavan",45690);
//		templet.update("update employees set salary=? where id=?", 10000, 1);
		templet.update("delete from employees where id=?",1);
		System.out.println("deleted....");
	}
}
