package com.sander.posto_combustivel.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "abastecimentos")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Abastecimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "bomba_de_combustivel_id")
    private BombaDeCombustivel bombasDeCombustivel;
    @Column(name = "data")
    private LocalDate  dataAbastecimento;
    @Column(name = "valor_total")
    private BigDecimal valorTotal;
    @Column(name = "quantidade_litros")
    private Long quantidadeLitros;
}
