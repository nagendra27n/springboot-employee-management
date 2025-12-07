package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	@Autowired
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
//	@PostMapping
//	public ResponseEntity<Employee> save(@RequestBody Employee e){
//		return ResponseEntity.ok(employeeService.save(e));
//	}
//	
//	@GetMapping
//	public List<Employee> findAll(){
//		return employeeService.findAll();
//	}
//	
//	@GetMapping("/{id}")
//	public Employee get(@PathVariable Long id) {
//		return employeeService.getById(id);
//	}
	
	@PostMapping
	public ResponseEntity<EmployeeDTO> save(@Valid @RequestBody EmployeeDTO dto){
		return ResponseEntity.ok(employeeService.save(dto));
	}
	
	@GetMapping
	public List<EmployeeDTO> findAll(){
		return employeeService.findAll();
	}
	
	@GetMapping("/{id}")
	public EmployeeDTO get(@PathVariable Long id) {
		return employeeService.getById(id);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		employeeService.deleteById(id);
		return "Employee Deleted for the id" + id;
	}
	
	

}
