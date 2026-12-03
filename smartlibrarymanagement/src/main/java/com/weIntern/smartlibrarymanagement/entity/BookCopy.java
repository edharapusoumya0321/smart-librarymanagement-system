package com.weIntern.smartlibrarymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "book_copies")
@Data
public class BookCopy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(unique = true, nullable = false)
    private String copyNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CopyStatus status;
}
