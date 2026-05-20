package com.info.testdithree;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.info.testdithree.entity.Student;

@Configuration
public class JavaConfig {
   
	@Bean
	public Student getStudent() {
		Student s = new Student();
		s.setId(101);
		s.setName("Khushi");
	    s.setCourse("ITEP");
	    return s;
	}
}
