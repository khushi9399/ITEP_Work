package com.info.testdithree;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.info.testdithree.*;
import com.info.testdithree.entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
       Student s = (Student) context.getBean("getStudent");
       System.out.println(s.getId()+"  "+s.getName()+"  "+s.getCourse());
    }
}
