package com.tekpyramid.spring_security.repository;


import com.tekpyramid.spring_security.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

}