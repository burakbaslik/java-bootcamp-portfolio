package com.burakbaslik.spring_data_jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "address")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @OneToOne(mappedBy = "address") //İlişkinin sahibi olmadığını belirtmek için yapılır
    //Burada OneToOne yazmasak da olur. Tek yönlü ilişki yapmamız yeterli olacaktır
    private Customer customer;

}
