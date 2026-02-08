package com.burakbaslik.spring_data_jpa.controller.impl;

import com.burakbaslik.spring_data_jpa.controller.IHomeController;
import com.burakbaslik.spring_data_jpa.dto.DtoHome;
import com.burakbaslik.spring_data_jpa.services.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/home")
public class HomeControllerImpl implements IHomeController {
    @Autowired
    private IHomeService homeService;
    @GetMapping("/list/{id}")
    @Override
    public DtoHome findHomeById(@PathVariable(name = "id") Long id) {
        return homeService.findHomeById(id);
    }
}
