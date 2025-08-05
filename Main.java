package com.durga.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.durga.Student;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Example of Achieving Dependency Injection Using Constructor  Method"); 
		
		String config_p = "/com/durga/resource/applicationContext.xml";
		
		ApplicationContext context = new ClassPathXmlApplicationContext(config_p);
		
		Student  std = (Student) context.getBean("stdid");
		
		std.display();

	}

}
