package com.zenbyte.leave.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zenbyte.leave.entity.Employee;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{ Optional<Employee> findByEmployeeId(String employeeId); boolean existsByEmployeeId(String employeeId); List<Employee> findByActiveTrueOrderByNameAsc(); List<Employee> findByNameContainingIgnoreCaseOrEmployeeIdContainingIgnoreCaseOrderByNameAsc(String name,String id); }