package com.burakbaslik.spring_data_jpa.services.impl;

import com.burakbaslik.spring_data_jpa.dto.DtoDepartment;
import com.burakbaslik.spring_data_jpa.dto.DtoEmployee;
import com.burakbaslik.spring_data_jpa.entity.Employee;
import com.burakbaslik.spring_data_jpa.repository.EmployeeRepository;
import com.burakbaslik.spring_data_jpa.services.IEmployeeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeServiceImpl implements IEmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<DtoEmployee> getEmployees() {
        List<DtoEmployee> dtoEmployeeList = new ArrayList<>();
        List<Employee> employeelist = employeeRepository.findAll();
        if(employeelist != null && !employeelist.isEmpty()){
            for (Employee employee : employeelist) {
                DtoEmployee dtoEmployee = new DtoEmployee();
                BeanUtils.copyProperties(employee, dtoEmployee);

                dtoEmployee.setDepartment(new DtoDepartment(employee.getDepartment().getId(),
                        employee.getDepartment().getDepartmentName()));
                dtoEmployeeList.add(dtoEmployee);
            }
        }

        return dtoEmployeeList;
    }
}
