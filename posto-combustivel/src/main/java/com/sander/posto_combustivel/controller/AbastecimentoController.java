package com.sander.posto_combustivel.controller;

import com.sander.posto_combustivel.infrastructure.entity.Abastecimento;
import com.sander.posto_combustivel.service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/abastecimento")
@RequiredArgsConstructor
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;


    public ResponseEntity<Void> abastercer(
            @RequestParam(name = "idBomba") Long idBomba, @RequestParam(name = "quantidadeLitros") Long litros) {

        abastecimentoService.abastecer(idBomba, litros);
        return ResponseEntity.accepted().build();

    }

    public ResponseEntity<List<Abastecimento>> buscarAbastecimentos(){
        return ResponseEntity.ok(abastecimentoService.buscarAbastecimentos());
    }

}
