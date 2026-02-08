package com.burakbaslik.spring_data_jpa.repository;

import com.burakbaslik.spring_data_jpa.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {
}
