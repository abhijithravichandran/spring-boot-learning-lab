package com.SpringWebTutorial.SpringMVCtutorial.controllers;


import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import com.SpringWebTutorial.SpringMVCtutorial.service.EmployeeService;
import org.apache.coyote.Response;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {


    private EmployeeService employeeService;

    EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @RequestMapping("{employeeId}")
    public ResponseEntity<EmployeeeDTO> getById(@PathVariable(name="employeeId")  Long id){
        Optional<EmployeeeDTO> employeeeDTO =  employeeService.getById(id);
        return employeeeDTO
                .map(employeeeDTO1 -> ResponseEntity.ok(employeeeDTO1))
                .orElse(ResponseEntity.notFound().build());
    }

    @RequestMapping
    public ResponseEntity<List<EmployeeeDTO>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.findAllEmployees());

    }

    @PostMapping
    public ResponseEntity<EmployeeeDTO> createNewEmployee(@RequestBody EmployeeeDTO inputEmployee){
        EmployeeeDTO employeeDTO =  employeeService.createNewEmployee(inputEmployee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeDTO);
    }

//    Update the whole employee data, in other words, replace it.
    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeeDTO> updateEmployeeById(@RequestBody EmployeeeDTO employeeeDTO, @PathVariable Long employeeId){
        EmployeeeDTO employeeeDTO1 = employeeService.updateEmployeeById(employeeeDTO, employeeId);
        return ResponseEntity.ok(employeeeDTO1);
    }

    @DeleteMapping("/{employeeId}")
    public  ResponseEntity deleteEmployeeById(@PathVariable Long employeeId){
        boolean status = employeeService.deleteEmployeeById(employeeId);
        if(status) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{employeeId}")
    public ResponseEntity<EmployeeeDTO> updatePartialEmployeeById(@PathVariable Long employeeId, @RequestBody Map<String,Object> updates){
        EmployeeeDTO employeeeDTO  = employeeService.updatePartialEmployeeById(employeeId,updates);
        if(employeeeDTO==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeeDTO);
    }


}
