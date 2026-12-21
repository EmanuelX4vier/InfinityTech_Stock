package com.infinity.crud.entity;

import com.infinity.crud.enums.PaymentMeth;
import jakarta.persistence.*;

import java.time.LocalDateTime;

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPayment;

    @Column(nullable = false)
    private double valueTotal;

    @Column(nullable = false)
    private double valeuPaid;

    @Enumerated(EnumType.STRING)
    private PaymentMeth paymentMeth;

    @Column(nullable = false, updatable = true)
    private LocalDateTime dateRegister;

    @PrePersist
    private void dateRegister(){
        this.dateRegister = LocalDateTime.now();
    }
}
