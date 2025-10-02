package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "prijemnice")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prijemnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPrijemnica;

    private LocalDateTime datumVreme;
    private Double ukupanIznos;

    @ManyToOne
    @JoinColumn(name = "idKonobar", nullable = false)
    private Konobar konobar;

    @OneToMany(mappedBy = "prijemnica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaPrijemnice> stavke;
}
