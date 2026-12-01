package com.springdependencyinjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext containerApplicationContext=new ClassPathXmlApplicationContext("beans.xml");
		User user = containerApplicationContext.getBean("user", User.class);
		Address address = containerApplicationContext.getBean("address", Address.class);
		Product product = containerApplicationContext.getBean("product", Product.class);
//		System.out.println(user);
//		System.out.println(address);
		System.out.println(product);
	}
}
