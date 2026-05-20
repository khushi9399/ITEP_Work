package com.info.xmlConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.info.xmlConfiguration.entity.Employee;

public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
       Employee e = (Employee) context.getBean("emp");
       System.out.println(e);
       
       System.out.println(e.getId()+" "+e.getName()+ " "+e.getDepartment());
    }
}
