package com.multipleclasses;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@Primary
@Scope("prototype")
public class Airtel implements Sim{
	@PostConstruct
	public void init() {
		System.out.println("Data seeding from Airtel");
	}
	@PreDestroy
	public void destroy() {
		System.out.println("Destroy calling");
	}
	public Airtel() {
		System.out.println("Airtel object created");
	}
	@Override
	public void call() {
		System.out.println("Airtel calling");
	}
}
