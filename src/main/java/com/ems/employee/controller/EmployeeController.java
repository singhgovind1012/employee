package com.ems.employee.controller;

import com.ems.employee.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/api/v1/employees")
public interface EmployeeController {

    @PostMapping
    ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody EmployeeDto employee);

    @GetMapping("/{id}")
    ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id);

    @GetMapping
    ResponseEntity<List<EmployeeDto>> getAllEmployees();

    @PutMapping("/{id}")
    ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto employee);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteEmployee(@PathVariable Long id);
}
