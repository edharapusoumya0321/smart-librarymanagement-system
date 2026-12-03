package com.weIntern.smartlibrarymanagement.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "library_settings")
@Data
public class LibrarySetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer borrowingLimit;

    @Column(nullable = false)
    private Integer loanDurationDays;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal finePerDay;
}
