package com.burakbaslik.controller;

import com.burakbaslik.dto.DtoEmployee;

public interface RestEmployeeController {
    public DtoEmployee findEmployeeById(Long id);
}
