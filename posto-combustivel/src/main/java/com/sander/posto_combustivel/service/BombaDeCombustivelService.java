package com.sander.posto_combustivel.service;

import com.sander.posto_combustivel.infrastructure.entity.BombaDeCombustivel;
import com.sander.posto_combustivel.infrastructure.repository.BombaDeCombustivelRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustivelRepository bombaRepository;

    public void criarBombaCombustivel(BombaDeCombustivel bombaDeCombustivel){

         bombaRepository.save(bombaDeCombustivel);

    }
@Transactional
    public void deletarBombaCombustivel(Long id){
        bombaRepository.deleteById(id);
    }

    public List<BombaDeCombustivel> buscarBombaCombustivel(){

        return  bombaRepository.findAll();
    }

    public BombaDeCombustivel buscarBombaCombustivelPorID(Long id){
        return  bombaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bomba  de Combustivel não encontrado"));

    }

    public BombaDeCombustivel alterarBomba(BombaDeCombustivel bombaDeCombustivel, Long id){

        BombaDeCombustivel bomba = buscarBombaCombustivelPorID(id);
        bomba.setId(id);
        return bombaRepository.save(bomba);

    }
}
