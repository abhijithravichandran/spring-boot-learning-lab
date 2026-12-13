package com.SpringWebTutorial.SpringMVCtutorial.service;

import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    private ModelMapper mapper;

    EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public EmployeeeDTO getById(Long id) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
        return mapper.map(employeeEntity,EmployeeeDTO.class);
    }

    public List<EmployeeEntity> findAllEmployees() {
        return employeeRepository.findAll();
    }

    public EmployeeEntity createNewEmployee(EmployeeEntity inputEmployee) {
        return employeeRepository.save(inputEmployee);
    }
}
