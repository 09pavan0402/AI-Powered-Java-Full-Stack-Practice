package com.springcontext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext containerContext=new ClassPathXmlApplicationContext("beans.xml");
		Employee employee=containerContext.getBean("emp", Employee.class);
		System.out.println(employee);
	}
	private static void Student(ApplicationContext containerContext) {
		Student student= containerContext.getBean("st", Student.class);
		System.out.println(student);
		ApplicationContext containerContext2=new ClassPathXmlApplicationContext("beans.xml");
		Student student2= containerContext2.getBean("st2", Student.class);
		System.out.println(student2);
		Student student3= containerContext2.getBean("st3", Student.class);
		System.out.println(student3);
	}
	
}
