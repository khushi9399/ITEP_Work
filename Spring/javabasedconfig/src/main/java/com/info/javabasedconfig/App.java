package com.info.javabasedconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.info.javabasedconfig.entity.Employee;

public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
      Employee e = (Employee) context.getBean("getEmployee");
      System.out.println(e.getId()+"  "+e.getName()+" "+e.getDepartment());
    }
}