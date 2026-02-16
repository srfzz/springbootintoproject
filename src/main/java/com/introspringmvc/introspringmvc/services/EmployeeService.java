package com.introspringmvc.introspringmvc.services;

import com.introspringmvc.introspringmvc.EmployeeDto.EmployeeDto;
import com.introspringmvc.introspringmvc.entity.EmployeeEntity;
import com.introspringmvc.introspringmvc.exceptions.ResourceNotFoundException;
import com.introspringmvc.introspringmvc.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {


    private final EmployeeRepository employeeRepository;
    private final ModelMapper mapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    public Optional<EmployeeDto> findById(Long id) {
//  Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id);

//        return mapper.map(employeeEntity, EmployeeDto.class);
        return employeeRepository.findById(id).map(employee -> mapper.map(employee, EmployeeDto.class));
    }
    public List<EmployeeDto> findAll()
    {
     List<EmployeeEntity> employeeEntity= employeeRepository.findAll();

      return   employeeEntity.stream().map(employee -> mapper.map(employee, EmployeeDto.class)).toList();
    }
    public EmployeeDto save(EmployeeDto employeeDto) {
             EmployeeEntity toSaveEntity=mapper.map(employeeDto,EmployeeEntity.class);
             toSaveEntity = employeeRepository.save(toSaveEntity);
             return mapper.map(toSaveEntity, EmployeeDto.class);
    }
    public EmployeeDto updateEmployeeById(Long employeeId ,EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity=mapper.map(employeeDto,EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity =employeeRepository.save(employeeEntity);
        return  mapper.map(savedEmployeeEntity,EmployeeDto.class);
    }
    public boolean deleteEmployeeById(Long employeeId) {
        boolean chcekExists = employeeRepository.existsById(employeeId);
if(!chcekExists)
{
    throw new ResourceNotFoundException("Employee not Found with ID: " + employeeId);
}
            employeeRepository.deleteById(employeeId);
            return true;

    }
    public EmployeeDto updateEmployeePartialById(Long employeeId, Map<String,Object> updates) {
        boolean doesIdExist=employeeRepository.findById(employeeId).isPresent();
        if(!doesIdExist) {
throw new ResourceNotFoundException("Employee not Found with ID: " + employeeId);
        }
            EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).get();
            updates.forEach((key,value)->
                    {
                      Field field =ReflectionUtils.findField(EmployeeEntity.class,key);
                      if(field != null)
                      {
                          field.setAccessible(true);
                          ReflectionUtils.setField(field,employeeEntity,value);
                      }
                    }
                    );
            return mapper.map(employeeEntity,EmployeeDto.class);


    }
}
