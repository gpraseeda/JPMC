package com.javareact.employee_server.controller;


import com.javareact.employee_server.entity.Employee;
import com.javareact.employee_server.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class EmployeeController {
    private EmployeeService employeeService;


    public Employee postEmployee(Employee employee){
        return employeeService.postEmployee(employee);
    }
}
