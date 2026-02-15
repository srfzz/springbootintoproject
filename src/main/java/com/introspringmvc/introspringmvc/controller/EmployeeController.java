package com.introspringmvc.introspringmvc.controller;

import com.introspringmvc.introspringmvc.EmployeeDto.EmployeeDto;
import com.introspringmvc.introspringmvc.entity.EmployeeEntity;
import com.introspringmvc.introspringmvc.repository.EmployeeRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path="/api/v1/employees")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;
    private final StringRedisTemplate redisTemplate;
    public EmployeeController(EmployeeRepository employeeRepository,StringRedisTemplate redisTemplate) {
        this.employeeRepository = employeeRepository;
        this.redisTemplate = redisTemplate;
    }


    @GetMapping(path="/{employeeId}")
    public EmployeeEntity getEmployee(@PathVariable long employeeId) {
        return employeeRepository.findById(employeeId).orElseThrow(()->new  IllegalArgumentException("This Employee Id Does exits"));

//        LocalDate dob=LocalDate.of(1998,12,23);
//        EmployeeDto employeeDto = new EmployeeDto(employeeId,"Sarfaraj","lastName",500.00,dob,true);
//        return employeeDto;
    }
    @GetMapping()
    public List<EmployeeEntity> getEmployees(@RequestParam(required = false ,name = "name") String firstName, @RequestParam(required = false) String lastName) {
 return employeeRepository.findAll();
    }

    @PostMapping()
    public EmployeeEntity postEmployee(@RequestBody EmployeeEntity employeeEntity) {
        employeeEntity = employeeRepository.save(employeeEntity);
        return employeeEntity;


    }
}
