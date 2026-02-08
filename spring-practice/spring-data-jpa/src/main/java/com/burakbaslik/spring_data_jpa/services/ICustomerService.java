package com.burakbaslik.spring_data_jpa.services;

import com.burakbaslik.spring_data_jpa.dto.DtoCustomer;

public interface ICustomerService {
    public DtoCustomer getCustomerById(Long id);
}
