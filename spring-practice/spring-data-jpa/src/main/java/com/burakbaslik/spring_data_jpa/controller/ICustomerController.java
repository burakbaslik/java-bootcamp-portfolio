package com.burakbaslik.spring_data_jpa.controller;

import com.burakbaslik.spring_data_jpa.dto.DtoCustomer;

public interface ICustomerController {
    public DtoCustomer getCustomerById(Long id);
}
