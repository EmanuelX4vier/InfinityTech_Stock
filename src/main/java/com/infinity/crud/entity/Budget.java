package com.infinity.crud.entity;

import com.infinity.crud.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "budgets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBudget;

    @ManyToOne
    @JoinColumn(name = "IdClient", nullable = false)
    private Long idClient;

    @Builder.Default
    @OneToMany(mappedBy = "budget")
    private List<Product> products = new ArrayList<>();

    @Builder.Default
    @Column(nullable = false)
    private double valueTotal = 0;

    @Builder.Default
    @Column(nullable = false)
    private double valuePaid = 0;

    @Builder.Default
    @Column(nullable = false)
    private double valueRemaining = 0;

    @ManyToMany
    @Builder.Default
    @Column(nullable = false)
    private List<Payment> payments = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false)
    private Status status = Status.EM_ANDAMENTO;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dateRegister;

    @PrePersist
    private void dateRegister(){
        this.dateRegister = LocalDateTime.now();
    }

}
