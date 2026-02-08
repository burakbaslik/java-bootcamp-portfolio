package com.burakbaslik.service;

import com.burakbaslik.dto.DtoEmployee;
import com.burakbaslik.model.Employee;
import org.springframework.stereotype.Service;


public interface IEmployeeService {
    public DtoEmployee findEmployeeById(Long id);
}
