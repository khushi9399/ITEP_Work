package com.info;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.info.entity.Employee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );
    	ApplicationContext context = new AnnotationConfigApplicationContext(AnnotationConfig.class);
    	Employee emp = context.getBean(Employee.class);  
    	System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getDepartment());
    }
}
