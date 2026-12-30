package com.example.employee_management_system.service;

import java.util.List;

import com.example.employee_management_system.dto.EmployeeRequest;
import com.example.employee_management_system.dto.EmployeeResponse;

public interface EmployeeService {


    EmployeeResponse createEmployee(EmployeeRequest request);


    EmployeeResponse getEmployeeById(Long id);


    List<EmployeeResponse> getAllEmployees();
    
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    
    void deleteEmployee(Long id);

}
