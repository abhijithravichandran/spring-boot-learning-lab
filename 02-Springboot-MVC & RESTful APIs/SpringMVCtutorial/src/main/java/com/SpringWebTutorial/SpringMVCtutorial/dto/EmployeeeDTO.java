package com.SpringWebTutorial.SpringMVCtutorial.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeeDTO {

    private Long id;

    private String name;

    private String email;

    private Integer age;

    private LocalDate dateOfJoining;

    @JsonProperty("isActive")
    private Boolean isActive;

    public EmployeeeDTO(){

    }

    public EmployeeeDTO(Long id, String name, String email, Integer age, LocalDate localDate, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.dateOfJoining = localDate;
        this.isActive = isActive;
    }


}
