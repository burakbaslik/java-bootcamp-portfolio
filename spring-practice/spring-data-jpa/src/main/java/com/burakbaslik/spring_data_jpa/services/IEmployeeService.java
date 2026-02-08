package com.burakbaslik.spring_data_jpa.services;

import com.burakbaslik.spring_data_jpa.dto.DtoDepartment;
import com.burakbaslik.spring_data_jpa.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeService {
    public List<DtoEmployee> getEmployees();
}
