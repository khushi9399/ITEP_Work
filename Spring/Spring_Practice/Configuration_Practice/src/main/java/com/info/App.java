package com.info;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.info.entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );
    	ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
    	Student s = (Student)context.getBean("student");
//    	System.out.println(s);
    	
    	System.out.println(s.getId()+" "+s.getName()+" "+s.getAge());
    }
}
