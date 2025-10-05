package com.javareact.employee_server.repository;


import com.javareact.employee_server.entity.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
