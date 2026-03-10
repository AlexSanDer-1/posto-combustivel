package com.sander.posto_combustivel.service;

import com.sander.posto_combustivel.infrastructure.entity.Abastecimento;
import com.sander.posto_combustivel.infrastructure.entity.BombaDeCombustivel;
import com.sander.posto_combustivel.infrastructure.repository.AbastecimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentosRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;


    public void abastecer(Long idBomba,Long litros){
        BombaDeCombustivel bomba = bombaDeCombustivelService.buscarBombaCombustivelPorID(idBomba);
        BigDecimal valorTotal = bomba.getTiposDeCombustivel()
                .getPrecoPorLitro().multiply(BigDecimal.valueOf(litros));

        Abastecimento abastecimento = Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombasDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(litros)
                .build();

        abastecimentosRepository.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimentos(){
        return abastecimentosRepository.findAll();
    }
}
