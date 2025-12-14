package com.workshop.constr;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentMain {

	public static void main(String[] args) {
		//create the IoCContainer
		// this is application context- this will read the annotations and creates spring beans
		ApplicationContext context =  new AnnotationConfigApplicationContext("com.workshop");
	
		String[] beans =  context.getBeanDefinitionNames();
		for (String bean : beans) {
			System.out.println(bean);
		}
		Student student = context.getBean("student",Student.class);
		System.out.println(student);
		
		
	}
}
