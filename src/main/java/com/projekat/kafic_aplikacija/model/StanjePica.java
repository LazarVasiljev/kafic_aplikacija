package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stanje_pica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StanjePica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idStanjePica;

    private Integer kolicina;
    private Integer minimalnaKolicina;

    @OneToOne
    @JoinColumn(name = "idPice", unique = true, nullable = false)
    private Pice pice;
}
