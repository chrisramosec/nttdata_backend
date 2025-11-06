package com.nttdata.customers_microservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue
    private UUID id;

    private String fullname;

    private String gender;

    private Integer age;

    @Column(unique = true, nullable = false)
    private String identification;

    private String address;

    private String telephone;
}
