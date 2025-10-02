package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPice;

    @Column(unique = true, nullable = false)
    private String naziv;
    private Double cena;

    @Enumerated(EnumType.STRING)
    private VrstaPica vrsta;
}
