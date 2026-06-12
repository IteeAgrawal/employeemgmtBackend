package com.employeeMgmt.emp.repository;

import com.employeeMgmt.emp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}