package com.sander.posto_combustivel.infrastructure.repository;

import com.sander.posto_combustivel.infrastructure.entity.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TiposDeCombustivelRepository  extends JpaRepository<TiposDeCombustivel,Long> {
}
