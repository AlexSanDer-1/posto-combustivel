package com.sander.posto_combustivel.controller;

import com.sander.posto_combustivel.infrastructure.entity.TiposDeCombustivel;
import com.sander.posto_combustivel.service.TiposDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipo-combustivel")
@RequiredArgsConstructor
public class TiposDeCombustivelController {

    private final TiposDeCombustivelService tiposDeCombustivelService;

    @PostMapping
    public ResponseEntity criarTipoCombustivel(@RequestBody TiposDeCombustivel tiposDeCombustivel){

       return ResponseEntity.accepted().body(tiposDeCombustivelService.criarTipoCombustivel(tiposDeCombustivel));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTipoCombustivel(@PathVariable(name = "id") Long id){
        tiposDeCombustivelService.deletarTipoCombustivel(id);
       return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<TiposDeCombustivel> alterarTipo(
            @RequestBody TiposDeCombustivel tiposDeCombustivel,@PathVariable( name = "id") Long id){

       return ResponseEntity.accepted()
                .body(tiposDeCombustivelService.alterarTipo(tiposDeCombustivel,id));

    }


    @GetMapping("/{id}")
    public ResponseEntity<TiposDeCombustivel> buscarTipoCombustivelPorID(@PathVariable(name = "id") Long id){
       return ResponseEntity.ok(tiposDeCombustivelService.buscarTipoCombustivelPorID(id));
    }
    @GetMapping
    public ResponseEntity<List<TiposDeCombustivel>> buscarTipoCombustivel(){
        return ResponseEntity.ok(tiposDeCombustivelService.buscarTiposCombustivel());
    }



}
