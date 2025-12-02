package com.ems.employee.controller;

import com.ems.employee.dto.EmployeeDto;
import com.ems.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeControllerImpl implements EmployeeController{

    @Autowired
    private EmployeeService employeeService;


    @Override
    public ResponseEntity<EmployeeDto> createEmployee(EmployeeDto employee) {
        EmployeeDto saved = employeeService.createEmployee(employee);
        return ResponseEntity.ok(saved);
    }

    @Override
    public ResponseEntity<EmployeeDto> getEmployeeById(Long id) {
        EmployeeDto dto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(dto);
    }

    @Override
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> list = employeeService.getAllEmployees();
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<EmployeeDto> updateEmployee(Long id, EmployeeDto employee) {
        EmployeeDto updated = employeeService.updateEmployee(id, employee);
        return ResponseEntity.ok(updated);
    }

    @Override
    public ResponseEntity<Void> deleteEmployee(Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
