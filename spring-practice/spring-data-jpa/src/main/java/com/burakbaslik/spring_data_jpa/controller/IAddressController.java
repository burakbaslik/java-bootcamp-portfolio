package com.burakbaslik.spring_data_jpa.controller;

import com.burakbaslik.spring_data_jpa.dto.DtoAddress;

public interface IAddressController {
    public DtoAddress getAddressById(Long id);
}
