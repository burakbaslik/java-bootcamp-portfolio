package com.burakbaslik.spring_data_jpa.repository;

import com.burakbaslik.spring_data_jpa.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
