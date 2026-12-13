package com.SpringWebTutorial.SpringMVCtutorial.controllers;


import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {


    private EmployeeRepository employeeRepository;

    EmployeeController(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    @RequestMapping("{employeeId}")
    public EmployeeEntity getById(@PathVariable(name="employeeId")  Long id){
        return employeeRepository.findById(id).orElse(null);
    }

    @RequestMapping
    public List<EmployeeEntity> getAllEmployees(){
        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee){
        return employeeRepository.save(inputEmployee);
    }

//    @GetMapping
//    public String getAge(@RequestParam(required = false) Integer age,
//                         @RequestParam(required = false) String name){
//        return "Hi my age is "+age + " and my name is "+name;
//    }

}
