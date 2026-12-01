package com.springcontext;

import java.util.List;
import java.util.Map;

public class Employee {
	int empId;
	String empName;
	int empSalary;
	List<String> skills;
	Map<String, Integer> education;
	public Employee() {
		super();
	}
	public Employee(int empId, String empName, int empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(int empSalary) {
		this.empSalary = empSalary;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	
	public Map<String, Integer> getEducation() {
		return education;
	}
	public void setEducation(Map<String, Integer> education) {
		this.education = education;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", skills=" + skills
				+ ", education=" + education + "]";
	}
	
	
}
