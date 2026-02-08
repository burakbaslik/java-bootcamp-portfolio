package com.burakbaslik.spring_data_jpa.services;

import com.burakbaslik.spring_data_jpa.dto.DtoAddress;


public interface IAddressService {
    public DtoAddress getAddressById(Long id);
}
