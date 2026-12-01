package com.springdependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.multipleclasses.SimTest;

public class Test {
	public static void main(String[] args) {
		ApplicationContext containerApplicationContext=new AnnotationConfigApplicationContext(Config.class);
		User user = containerApplicationContext.getBean("user", User.class);
		System.out.println(user);
		System.out.println("=====================");
		SimTest simTest = containerApplicationContext.getBean("simTest", SimTest.class);
		simTest.test();
	}
}
