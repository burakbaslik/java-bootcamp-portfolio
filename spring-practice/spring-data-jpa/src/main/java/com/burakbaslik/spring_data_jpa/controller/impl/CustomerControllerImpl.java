package com.burakbaslik.spring_data_jpa.controller.impl;

import com.burakbaslik.spring_data_jpa.controller.ICustomerController;
import com.burakbaslik.spring_data_jpa.dto.DtoCustomer;
import com.burakbaslik.spring_data_jpa.services.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/customer")
public class CustomerControllerImpl implements ICustomerController {
    @Autowired
    private ICustomerService customerService;
    @GetMapping("/list/{id}")
    @Override
    public DtoCustomer getCustomerById(@PathVariable("id") Long id) {
        return customerService.getCustomerById(id);
    }
}
