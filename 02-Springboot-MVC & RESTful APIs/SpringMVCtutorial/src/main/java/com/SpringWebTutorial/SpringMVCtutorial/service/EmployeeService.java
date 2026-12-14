package com.SpringWebTutorial.SpringMVCtutorial.service;

import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    private ModelMapper mapper;

    EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper){
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    public EmployeeeDTO getById(Long id) {
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
        return mapper.map(employeeEntity,EmployeeeDTO.class);
    }

    public List<EmployeeeDTO> findAllEmployees() {
        List<EmployeeEntity> employeeEntities =  employeeRepository.findAll();
        return employeeEntities.
                stream().
                map(employeeEntity -> mapper.map(employeeEntity, EmployeeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeeDTO createNewEmployee(EmployeeeDTO inputEmployee) {
        EmployeeEntity toSaveEntity = mapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity saveEmployeeEntity = employeeRepository.save(toSaveEntity);
        return mapper.map(saveEmployeeEntity,EmployeeeDTO.class);
    }
}
