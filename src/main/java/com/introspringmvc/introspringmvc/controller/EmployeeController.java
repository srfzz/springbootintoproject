package com.introspringmvc.introspringmvc.controller;

import com.introspringmvc.introspringmvc.EmployeeDto.EmployeeDto;
import com.introspringmvc.introspringmvc.exceptions.ResourceNotFoundException;
import com.introspringmvc.introspringmvc.config.ApiResponse;
import com.introspringmvc.introspringmvc.services.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path="/api/v1/employees")
public class EmployeeController {
private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path="/{employeeId}")
    public ResponseEntity<ApiResponse<EmployeeDto>> getEmployee(@PathVariable Long employeeId) {
        EmployeeDto employeeDto = employeeService.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + employeeId));

        ApiResponse<EmployeeDto> response = new ApiResponse<>(
                true,
                "Employee retrieved successfully",
                employeeDto,
                LocalDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping()
    public ResponseEntity<ApiResponse<List<EmployeeDto>>> getEmployees(@RequestParam(required = false ,name = "name") String firstName, @RequestParam(required = false) String lastName) {
 List<EmployeeDto> employeeDto= employeeService.findAll();
 ApiResponse<List<EmployeeDto>> response=new ApiResponse<>(
         true,
         "Sucessfull",
         employeeDto,
         LocalDateTime.now()
 );
 return ResponseEntity.ok(response);
    }

    @PostMapping()
    public EmployeeDto postEmployee(@RequestBody @Valid EmployeeDto employeeDto) {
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
    @PatchMapping(path = "/{employeeId}")
    public EmployeeDto updatePartialEmployeeById(@PathVariable Long employeeId,@RequestBody Map<String,Object> updates) {
        return employeeService.updateEmployeePartialById(employeeId,updates);
    }
}
