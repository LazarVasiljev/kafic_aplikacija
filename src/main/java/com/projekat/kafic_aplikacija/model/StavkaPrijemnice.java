package com.projekat.kafic_aplikacija.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "stavke_prijemnice",
        uniqueConstraints = @UniqueConstraint(columnNames = {"idPrijemnica", "rbStavkaPrijemnice"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StavkaPrijemnice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer rbStavkaPrijemnice;
    private Integer kolicina;
    private Double nabavnaCena;
    private Double iznosStavke;

    @ManyToOne
    @JoinColumn(name = "idPrijemnica", nullable = false)
    private Prijemnica prijemnica;

    @ManyToOne
    @JoinColumn(name = "idPice", nullable = false)
    private Pice pice;
}
