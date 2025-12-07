package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoder implements CommandLineRunner {
	
	private final EmployeeRepository repo;
	
	public DataLoder(EmployeeRepository repo) {
		this.repo = repo;
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method 

        Employee emp1 = new Employee("John", "john@mail.com", "IT", (double) 55000);
        Employee emp2 = new Employee("Sara", "sara@mail.com", "HR", (double) 45000);
        
        repo.save(emp1);
        repo.save(emp2);
		
	}
	
	

}
