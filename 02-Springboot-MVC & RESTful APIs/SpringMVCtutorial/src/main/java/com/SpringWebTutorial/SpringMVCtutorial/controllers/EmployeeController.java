package com.SpringWebTutorial.SpringMVCtutorial.controllers;


import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import com.SpringWebTutorial.SpringMVCtutorial.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {


    private EmployeeService employeeService;

    EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @RequestMapping("{employeeId}")
    public EmployeeeDTO getById(@PathVariable(name="employeeId")  Long id){
        return employeeService.getById(id);
    }

    @RequestMapping
    public List<EmployeeEntity> getAllEmployees(){
        return employeeService.findAllEmployees();

    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee){
        return employeeService.createNewEmployee(inputEmployee);
    }


}
