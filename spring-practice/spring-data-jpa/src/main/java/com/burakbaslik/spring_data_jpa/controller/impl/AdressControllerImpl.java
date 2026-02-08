package com.burakbaslik.spring_data_jpa.controller.impl;

import com.burakbaslik.spring_data_jpa.controller.IAddressController;
import com.burakbaslik.spring_data_jpa.dto.DtoAddress;
import com.burakbaslik.spring_data_jpa.services.IAddressService;
import com.burakbaslik.spring_data_jpa.services.impl.AddressServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/address")
public class AdressControllerImpl implements IAddressController {
    @Autowired
    private IAddressService addressService;
    @GetMapping("/list/{id}")
    @Override
    public DtoAddress getAddressById(@PathVariable(name = "id") Long id) {
        return addressService.getAddressById(id);
    }
}
