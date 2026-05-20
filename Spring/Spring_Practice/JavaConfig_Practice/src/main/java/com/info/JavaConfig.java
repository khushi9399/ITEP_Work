package com.info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.info.entity.Employee;

@Configuration
public class JavaConfig {

	@Bean
	public Employee getEmployee() {
		Employee emp = new Employee();
		
		emp.setId(1);
		emp.setName("Anisha");
		emp.setDepartment("CS");
		
		return emp;
	}
}
