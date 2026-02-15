package com.introspringmvc.introspringmvc.services;

import com.introspringmvc.introspringmvc.EmployeeDto.EmployeeDto;
import com.introspringmvc.introspringmvc.entity.EmployeeEntity;
import com.introspringmvc.introspringmvc.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeService {


    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeEntity findById(long id) {
   return employeeRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Resuorce not found"));
    }
    public List<EmployeeEntity> findAll()
    {
        return employeeRepository.findAll();
    }
    public EmployeeEntity save(EmployeeEntity InputEmployeeEntity) {
  return employeeRepository.save(InputEmployeeEntity);
    }
}
