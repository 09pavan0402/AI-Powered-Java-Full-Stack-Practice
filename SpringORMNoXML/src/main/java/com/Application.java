package com;

import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.config.Configs;
import com.dao.StudentDAO;
import com.entity.Student;

public class Application {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(Configs.class);
		StudentDAO studentDAO = context.getBean("studentDAO", StudentDAO.class);
//		save(studentDAO);
//		select(studentDAO);
//		update(studentDAO);
		delete(studentDAO);
	}
	private static void save(StudentDAO studentDAO) {
		Student st=new Student("gopi",80);
		studentDAO.saveStudent(st);
		Student st2=new Student("monika",60);
		studentDAO.saveStudent(st2);
	}
	private static void select(StudentDAO studentDAO) {
		Student student = studentDAO.getStudent(1);
		System.out.println(student);
	}
	private static void update(StudentDAO studentDAO) {
		Student student = studentDAO.getStudent(2);
		student.setMarks(90);
		studentDAO.updateStudent(student);
	}
	private static void delete(StudentDAO studentDAO) {
		Student st = new Student(4,"",0);
		studentDAO.deleteStudent(st);
	}
}
