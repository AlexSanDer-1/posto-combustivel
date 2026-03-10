package com.sander.posto_combustivel.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "bomba_de_combustivel")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BombaDeCombustivel {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome")
    private String nome;
    @ManyToOne
    @JoinColumn(name = "combustivel_id" )
    private  TiposDeCombustivel tiposDeCombustivel;

}
