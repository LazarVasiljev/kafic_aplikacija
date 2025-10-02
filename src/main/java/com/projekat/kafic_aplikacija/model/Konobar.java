package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "konobari")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Konobar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idKonobar;

    private String ime;
    private String prezime;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String lozinka;

    private boolean menadzer;
}
