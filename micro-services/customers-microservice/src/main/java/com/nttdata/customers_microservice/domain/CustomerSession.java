package com.nttdata.customers_microservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name="customer_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerSession {
    @Id
    @GeneratedValue
    @Column(name="customer_session_id")
    private UUID customerSessionId;

    @OneToOne(optional=false, cascade = CascadeType.ALL)
    @JoinColumn(name="customer_id", unique = true, nullable = false)
    private Customer customer;

    @Column(nullable=false)
    private String password;

    @Column(nullable=false)
    private Boolean status = true;
}
