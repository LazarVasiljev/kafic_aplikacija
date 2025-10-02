package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "stavke_prijemnice",
        uniqueConstraints = @UniqueConstraint(columnNames = {"idRacun", "rbStavkaRacuna"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StavkaRacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer rbStavkaRacuna;
    private Integer kolicina;
    private Double cena;
    private Double iznosStavke;

    @ManyToOne
    @JoinColumn(name = "idRacun", nullable = false)
    private Racun racun;

    @ManyToOne
    @JoinColumn(name = "idPice", nullable = false)
    private Pice pice;
}
