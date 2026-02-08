package com.burakbaslik.spring_data_jpa.services;

import com.burakbaslik.spring_data_jpa.dto.DtoHome;

public interface IHomeService {
    public DtoHome findHomeById(Long id);
}
