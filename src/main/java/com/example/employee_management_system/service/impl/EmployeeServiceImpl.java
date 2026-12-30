package com.example.employee_management_system.service.impl;

import com.example.employee_management_system.dto.EmployeeRequest;
import com.example.employee_management_system.dto.EmployeeResponse;
import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.exception.ResourceNotFoundException;
import com.example.employee_management_system.repository.EmployeeRepository;
import com.example.employee_management_system.service.EmployeeService;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository employeeRepository;


    public EmployeeServiceImpl(EmployeeRepository employeeRepository){

        this.employeeRepository = employeeRepository;

    }


    @Override
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {


        Employee employee = new Employee();

        employee.setFirstName(request.getFirstName());

        employee.setLastName(request.getLastName());

        employee.setEmail(request.getEmail());

        employee.setDepartment(request.getDepartment());

        employee.setSalary(request.getSalary());


        Employee savedEmployee =
                employeeRepository.save(employee);


        return mapToResponse(savedEmployee);
    }



    @Override
    public EmployeeResponse getEmployeeById(Long id){


        Employee employee =
                employeeRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Employee not found : " + id
                        )
                );


        return mapToResponse(employee);

    }




    @Override
    public List<EmployeeResponse> getAllEmployees(){


        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }




    @Override
    @Transactional
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {


        Employee employee =
                employeeRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Employee not found : " + id
                        )
                );


        employee.setFirstName(request.getFirstName());

        employee.setLastName(request.getLastName());

        employee.setEmail(request.getEmail());

        employee.setDepartment(request.getDepartment());

        employee.setSalary(request.getSalary());


        Employee updatedEmployee =
                employeeRepository.save(employee);


        return mapToResponse(updatedEmployee);

    }




    @Override
    @Transactional
    public void deleteEmployee(Long id) {


        Employee employee =
                employeeRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Employee not found : " + id
                        )
                );


        employeeRepository.delete(employee);

    }




    private EmployeeResponse mapToResponse(Employee employee){


        return new EmployeeResponse(

                employee.getId(),

                employee.getFirstName(),

                employee.getLastName(),

                employee.getEmail(),

                employee.getDepartment(),

                employee.getSalary()

        );

    }


}