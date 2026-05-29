package com.cts.springexample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.springexample.model.Developer;
import com.cts.springexample.model.Student;

public class App
{
    public static void main( String[] args )
    {
 
    	ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
    
//    	Student obj = (Student) context.getBean("studentBean"); // getBean by Name (studentBean) -> id of the bean
//    	
//    	System.out.println(obj);
//   
//    	System.out.println("ID: "+obj.getStudentId()+" Name: "+obj.getStudentName()+" Course: "+obj.getStudentCourse());
    	
    	Developer dev = context.getBean(Developer.class); // getBean by Type (Developer)
    	
    	dev.build();
    }
}
