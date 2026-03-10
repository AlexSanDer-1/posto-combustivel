package com.sander.posto_combustivel.service;

import com.sander.posto_combustivel.infrastructure.entity.TiposDeCombustivel;
import com.sander.posto_combustivel.infrastructure.repository.TiposDeCombustivelRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TiposDeCombustivelService {

    private final TiposDeCombustivelRepository tiposRepository;

    public TiposDeCombustivel criarTipoCombustivel(TiposDeCombustivel tiposDeCombustivel){

      return    tiposRepository.save(tiposDeCombustivel);

    }
@Transactional
    public void deletarTipoCombustivel(Long id){
        tiposRepository.deleteById(id);
    }
    public List<TiposDeCombustivel> buscarTiposCombustivel(){

        return  tiposRepository.findAll();
    }

    public TiposDeCombustivel buscarTipoCombustivelPorID(Long id){
       return  tiposRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tipo de Combustivel não encontrado"));

    }

    public TiposDeCombustivel alterarTipo(TiposDeCombustivel tiposDeCombustivel,Long id){

        TiposDeCombustivel combustivel = buscarTipoCombustivelPorID(id);
        combustivel.setId(id);
        return tiposRepository.save(combustivel);

    }

}
