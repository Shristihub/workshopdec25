package com.workshop.setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmpMain {

	public static void main(String[] args) {
		//create the IoCContainer
		// this is application context- this will read the annotations and creates spring beans
		ApplicationContext context =  new AnnotationConfigApplicationContext("com.workshop");
	
		String[] beans =  context.getBeanDefinitionNames();
		for (String bean : beans) {
			System.out.println(bean);
		}
		System.out.println();		
		// get the spring bean from the IoContainer
		Employee employee = (Employee)context.getBean("employee");
		System.out.println(employee);
//		System.out.println(employee.getAddress().getCity());
		Address address = (Address)context.getBean("address");
		System.out.println(address);
		
		
		
	
		
		
		
		
		
		
		
		
	}
}
