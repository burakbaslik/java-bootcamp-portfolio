package com.burakbaslik.spring_data_jpa.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DtoAddress {
    private Long id;
    private String description;
    private DtoCustomer dtoCustomer;

}
