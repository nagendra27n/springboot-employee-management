package com.example.demo;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepo;
	private final ModelMapper modelMapper;
	
	@Autowired
	public EmployeeService(EmployeeRepository employeeRepo,ModelMapper modelMapper) {
		this.employeeRepo = employeeRepo;
		this.modelMapper = modelMapper;
	}
	
//	public Employee save(Employee e) {
//	return employeeRepo.save(e);
//	}
//	
//	public List<Employee> findAll(){
//		return employeeRepo.findAll();
//	}
//	
//	public Employee getById(Long id) {
//		return employeeRepo.findById(id).orElseThrow(() -> new  ResourceNotFoundException ("Employee Not Found With Id "+ id));
//	}
	
	public EmployeeDTO save(EmployeeDTO dto) {
		Employee emp = modelMapper.map(dto, Employee.class);
		Employee saved = employeeRepo.save(emp);
		return modelMapper.map(saved, EmployeeDTO.class);
	}
	
	public List<EmployeeDTO> findAll(){
		return employeeRepo.findAll().stream()
				.map(emp ->modelMapper.map(emp, EmployeeDTO.class))
				.collect(Collectors.toList());
	}
	
	public EmployeeDTO getById(Long id) {
		Employee emp = employeeRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found for id :"+ id));
		return modelMapper.map(emp, EmployeeDTO.class);
	}
	
	public void deleteById(Long id) {
		employeeRepo.deleteById(id);
	}

}
