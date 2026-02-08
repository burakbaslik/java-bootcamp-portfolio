package com.burakbaslik.controller.impl;

import com.burakbaslik.controller.RestEmployeeController;
import com.burakbaslik.dto.DtoEmployee;
import com.burakbaslik.service.impl.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeControllerImpl implements RestEmployeeController {
    @Autowired
    private EmployeeServiceImpl employeeServiceImpl;
    @GetMapping("/list/{id}")
    @Override
    public DtoEmployee findEmployeeById(@PathVariable(value = "id") Long id) {
        return employeeServiceImpl.findEmployeeById(id);
    }
}
