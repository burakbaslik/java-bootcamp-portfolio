package com.burakbaslik.spring_data_jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @OneToOne // İlişkinin sahibidir. Bu demek oluyorki çocuğu olmadan(Addresi) ilerleyemez. Ancak address oluşturulabilir ve bir customera bağlı olmayabilir
    private Address address;
}
