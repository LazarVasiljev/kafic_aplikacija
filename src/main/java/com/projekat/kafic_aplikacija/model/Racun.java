package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "racuni")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Racun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idRacun;

    private LocalDateTime datumVreme = LocalDateTime.now();
    private Double ukupanIznos;
    private boolean placen;

    @ManyToOne
    @JoinColumn(name = "idKonobar", nullable = false)
    private Konobar konobar;

    @ManyToOne
    @JoinColumn(name = "idSto", nullable = false)
    private Sto sto;

    @OneToMany(mappedBy = "racun", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaRacuna> stavke;
}
