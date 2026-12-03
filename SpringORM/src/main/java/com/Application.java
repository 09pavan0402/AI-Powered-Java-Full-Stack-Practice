package com;

import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dao.StudentDAO;
import com.entity.Student;

public class Application {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		StudentDAO studentDAO = context.getBean("studentDAO", StudentDAO.class);
		Student st = new Student(3,"",0);
		studentDAO.deleteStudent(st);
	}
	private static void save(StudentDAO studentDAO) {
		Student st=new Student("pavan",70);
		studentDAO.saveStudent(st);
		Student st2=new Student("bhanu",60);
		studentDAO.saveStudent(st2);
	}
	private static void select(StudentDAO studentDAO) {
		Student student = studentDAO.getStudent(1);
		System.out.println(student);
	}
	private static void update(StudentDAO studentDAO) {
		Student student = studentDAO.getStudent(2);
		student.setName("gopal");
		studentDAO.updateStudent(student);
	}
}
