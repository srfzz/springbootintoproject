package com.introspringmvc.introspringmvc.controller;

import com.introspringmvc.introspringmvc.EmployeeDto.EmployeeDto;
import com.introspringmvc.introspringmvc.entity.EmployeeEntity;
import com.introspringmvc.introspringmvc.repository.EmployeeRepository;
import com.introspringmvc.introspringmvc.services.EmployeeService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path="/api/v1/employees")
public class EmployeeController {
private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path="/{employeeId}")
    public EmployeeDto getEmployee(@PathVariable long employeeId) {
        return employeeService.findById(employeeId);

//        LocalDate dob=LocalDate.of(1998,12,23);
//        EmployeeDto employeeDto = new EmployeeDto(employeeId,"Sarfaraj","lastName",500.00,dob,true);
//        return employeeDto;
    }
    @GetMapping()
    public List<EmployeeDto> getEmployees(@RequestParam(required = false ,name = "name") String firstName, @RequestParam(required = false) String lastName) {
 return employeeService.findAll();
    }

    @PostMapping()
    public EmployeeDto postEmployee(@RequestBody EmployeeDto employeeDto) {
         return  employeeService.save(employeeDto);


    }
    @PutMapping(path="/{employeeId}")
    public EmployeeDto updateEmployeeById(@PathVariable Long employeeId,@RequestBody EmployeeDto employeeDto) {
        return  employeeService.updateEmployeeById(employeeId,employeeDto);
    }
    @DeleteMapping("/{employeeId}")
    public boolean deleteEmployeeById(@PathVariable Long employeeId) {
        return employeeService.deleteEmployeeById(employeeId);

    }
}
