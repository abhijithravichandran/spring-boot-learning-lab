package com.SpringWebTutorial.SpringMVCtutorial.service;

import com.SpringWebTutorial.SpringMVCtutorial.dto.EmployeeeDTO;
import com.SpringWebTutorial.SpringMVCtutorial.entities.EmployeeEntity;
import com.SpringWebTutorial.SpringMVCtutorial.repositories.EmployeeRepository;
import org.apache.el.util.ReflectionUtil;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.util.ReflectionUtils;

import javax.swing.text.html.Option;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    private ModelMapper mapper;

    EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper){
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    public Optional<EmployeeeDTO> getById(Long id) {
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);
        return employeeEntity.map(employeeEntity1 -> mapper.map(employeeEntity,EmployeeeDTO.class));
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

    public EmployeeeDTO updateEmployeeById(EmployeeeDTO employeeeDTO, Long employeeId) {
        EmployeeEntity employeeEntity = mapper.map(employeeeDTO,EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEntity = employeeRepository.save(employeeEntity);
        return mapper.map(savedEntity,EmployeeeDTO.class);
    }

    public boolean isExistedByEmployeeId(Long employeeId){
        return employeeRepository.existsById(employeeId);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        employeeRepository.deleteById(employeeId);

        if(isExistedByEmployeeId(employeeId)) return false;
        return true;
    }

    public EmployeeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        if(!isExistedByEmployeeId(employeeId)) return null;
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();


        updates.forEach((field,value) -> {
            Field fieldToBeUpddated = ReflectionUtils.findField(EmployeeEntity.class,field);
            fieldToBeUpddated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpddated,employeeEntity,value);
        });

        return mapper.map(employeeRepository.save(employeeEntity), EmployeeeDTO.class);
    }
}
