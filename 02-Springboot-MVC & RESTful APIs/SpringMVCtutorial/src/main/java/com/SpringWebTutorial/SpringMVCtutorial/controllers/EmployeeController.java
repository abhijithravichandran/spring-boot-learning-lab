package com.SpringWebTutorial.SpringMVCtutorial.controllers;


import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

//    @GetMapping("/{employeeId}")
//    public EmployeeeDTO getEmployeeById(@PathVariable Long employeeId){
//        return new EmployeeeDTO(employeeId,"Abhijith", "abhijithr@gmail.com", 22,LocalDate.of(2026,12,13),true);
//
//    }

    @GetMapping
    public String getAge(@RequestParam(required = false) Integer age,
                         @RequestParam(required = false) String name){
        return "Hi my age is "+age + " and my name is "+name;
    }

}
