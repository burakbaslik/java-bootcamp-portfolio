package com.burakbaslik.spring_data_jpa.controller;

import com.burakbaslik.spring_data_jpa.dto.DtoHome;
import org.springframework.web.bind.annotation.PathVariable;

public interface IHomeController {
    public DtoHome findHomeById(Long id);
}
