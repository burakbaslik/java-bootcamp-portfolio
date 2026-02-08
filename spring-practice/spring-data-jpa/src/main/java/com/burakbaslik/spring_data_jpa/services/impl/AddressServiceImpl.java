package com.burakbaslik.spring_data_jpa.services.impl;

import com.burakbaslik.spring_data_jpa.dto.DtoAddress;
import com.burakbaslik.spring_data_jpa.dto.DtoCustomer;
import com.burakbaslik.spring_data_jpa.entity.Address;
import com.burakbaslik.spring_data_jpa.entity.Customer;
import com.burakbaslik.spring_data_jpa.repository.AddressRepository;
import com.burakbaslik.spring_data_jpa.services.IAddressService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressServiceImpl implements IAddressService {
    @Autowired
    private AddressRepository addressRepository;
    @Override
    public DtoAddress getAddressById(Long id) {
        DtoAddress dtoAddress = new DtoAddress();
        Optional<Address> optional = addressRepository.findById(id);
        if(!optional.isPresent()) {
            return null;
        }
        Address address = optional.get();
        BeanUtils.copyProperties(address, dtoAddress);
        DtoCustomer dtoCustomer = new DtoCustomer();
        dtoCustomer.setId(address.getCustomer().getId());
        dtoCustomer.setName(address.getCustomer().getName());
        //dtoCustomer.setAddress(dtoAddress);
        dtoAddress.setDtoCustomer(dtoCustomer);
        return dtoAddress;
    }


}
