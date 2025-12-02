package com.ems.employee.service;

import com.ems.employee.dto.EmployeeDto;
import com.ems.employee.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto toDto(Employee employee) {
        if (employee == null) return null;
        return new EmployeeDto(
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }

    // DTO -> Entity
    public static Employee toEntity(EmployeeDto dto) {
        if (dto == null) return null;
        Employee employee = new Employee();
        employee.setName(dto.name());
        employee.setDepartment(dto.department());
        employee.setSalary(dto.salary());
        return employee;
    }

    public static void updateEntity(Employee employee, EmployeeDto dto) {
        employee.setName(dto.name());
        employee.setDepartment(dto.department());
        employee.setSalary(dto.salary());
    }

}
