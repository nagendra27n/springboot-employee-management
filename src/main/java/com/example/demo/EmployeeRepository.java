package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{
	
	List<Employee> findByDepartment(String department);
	
	
	@Query("select e from Employee e where e.salary> : salary")
	List<Employee> findHighestSalary(@Param("salary") double salary);

}
