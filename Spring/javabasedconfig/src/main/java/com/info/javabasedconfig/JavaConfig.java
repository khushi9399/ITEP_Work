package com.info.javabasedconfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.info.javabasedconfig.entity.Employee;

@Configuration
public class JavaConfig {
    
	@Bean
	public Employee getEmployee() {
		  Employee e = new Employee();
		  e.setId(100);
		  e.setName("Khushi");
		  e.setDepartment("Java Team");
		  return e;
	}
}
