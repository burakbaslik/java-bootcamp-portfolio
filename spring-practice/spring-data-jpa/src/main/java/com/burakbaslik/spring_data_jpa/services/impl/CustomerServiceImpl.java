package com.burakbaslik.spring_data_jpa.services.impl;

import com.burakbaslik.spring_data_jpa.dto.DtoAddress;
import com.burakbaslik.spring_data_jpa.dto.DtoCustomer;
import com.burakbaslik.spring_data_jpa.entity.Address;
import com.burakbaslik.spring_data_jpa.entity.Customer;
import com.burakbaslik.spring_data_jpa.repository.CustomerRepository;
import com.burakbaslik.spring_data_jpa.services.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Override
    public DtoCustomer getCustomerById(Long id) {
        DtoCustomer dtoCustomer = new DtoCustomer();
        DtoAddress dtoAddress = new DtoAddress();
        Optional<Customer> optional = customerRepository.findById(id);
        if(optional.isPresent()) {
            Customer customer = optional.get();
            Address address = optional.get().getAddress();
            BeanUtils.copyProperties(customer,dtoCustomer);
            BeanUtils.copyProperties(address,dtoAddress);
            dtoCustomer.setAddress(dtoAddress);
            return dtoCustomer;
        }
        else {
            return null;
        }

    }
}
