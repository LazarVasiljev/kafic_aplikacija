package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stolovi")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSto;

    @Column(unique = true)
    private String oznaka;

    private boolean slobodan;
}
