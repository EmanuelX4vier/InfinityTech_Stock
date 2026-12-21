package com.infinity.crud.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Diz ao banco que esse ID deve ser gerado automaticamente.
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String address;

    @OneToMany(mappedBy = "client")
    private List<Budget> budgets;

    @Column(name = "register_date", nullable = false, updatable = false)
    private LocalDateTime register;

    @PrePersist
    private void registerDate(){
        this.register = LocalDateTime.now();
    }

}
