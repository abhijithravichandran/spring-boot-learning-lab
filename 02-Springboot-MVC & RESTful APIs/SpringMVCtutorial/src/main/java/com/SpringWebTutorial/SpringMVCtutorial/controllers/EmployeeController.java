package com.SpringWebTutorial.SpringMVCtutorial.controllers;


import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import com.SpringWebTutorial.SpringMVCtutorial.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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
    public List<EmployeeeDTO> getAllEmployees(){
        return employeeService.findAllEmployees();

    }

    @PostMapping
    public EmployeeeDTO createNewEmployee(@RequestBody EmployeeeDTO inputEmployee){
        return employeeService.createNewEmployee(inputEmployee);
    }

//    Update the whole employee data, in other words, replace it.
    @PutMapping("/{employeeId}")
    public EmployeeeDTO updateEmployeeById(@RequestBody EmployeeeDTO employeeeDTO, @PathVariable Long employeeId){
        return employeeService.updateEmployeeById(employeeeDTO, employeeId);
    }

    @DeleteMapping("/{employeeId}")
    public  void deleteEmployeeById(@PathVariable Long employeeId){
        employeeService.deleteEmployeeById(employeeId);
    }

    @PatchMapping("/{employeeId}")
    public EmployeeeDTO updatePartialEmployeeById(@PathVariable Long employeeId,@RequestBody Map<String,Object> updates){
        return employeeService.updatePartialEmployeeById(employeeId,updates);
    }


}
