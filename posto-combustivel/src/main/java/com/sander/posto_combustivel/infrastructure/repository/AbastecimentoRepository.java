package com.sander.posto_combustivel.infrastructure.repository;

import com.sander.posto_combustivel.infrastructure.entity.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento,Long> {
}
