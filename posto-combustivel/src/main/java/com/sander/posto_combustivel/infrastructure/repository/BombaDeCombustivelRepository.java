package com.sander.posto_combustivel.infrastructure.repository;

import com.sander.posto_combustivel.infrastructure.entity.BombaDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombaDeCombustivelRepository extends JpaRepository<BombaDeCombustivel,Long> {
}
