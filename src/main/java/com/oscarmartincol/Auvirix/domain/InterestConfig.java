package com.oscarmartincol.Auvirix.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class InterestConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Account account;

    private BigDecimal annualRate;

    @Enumerated(EnumType.STRING)
    private InterestType type;

    private LocalDate lastAppliedDate;
}
