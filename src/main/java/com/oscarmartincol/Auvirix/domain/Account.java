package com.oscarmartincol.Auvirix.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bankName;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private String currency;

    private BigDecimal balance;

}
