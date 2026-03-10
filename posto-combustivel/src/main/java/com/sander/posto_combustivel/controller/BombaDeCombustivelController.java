package com.sander.posto_combustivel.controller;

import com.sander.posto_combustivel.infrastructure.entity.BombaDeCombustivel;
import com.sander.posto_combustivel.service.BombaDeCombustivelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bomba-combustivel")
@RequiredArgsConstructor
public class BombaDeCombustivelController {


    private final BombaDeCombustivelService bombaDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criarBombaCombustivel(@RequestBody BombaDeCombustivel bomba){

        bombaDeCombustivelService.criarBombaCombustivel(bomba);
        return ResponseEntity.accepted().build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBombaCombustivel(@PathVariable(name = "id") Long id){
        bombaDeCombustivelService.deletarBombaCombustivel(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<BombaDeCombustivel> alterarBomba(
            @RequestBody BombaDeCombustivel bomba,@PathVariable( name = "id") Long id){

        return ResponseEntity.accepted()
                .body(bombaDeCombustivelService.alterarBomba(bomba,id));

    }

    @GetMapping("/{id}")
    public ResponseEntity<BombaDeCombustivel> buscarBombaCombustivelPorID(@PathVariable(name = "id") Long id){
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombaCombustivelPorID(id));
    }

    @GetMapping
    public ResponseEntity<List<BombaDeCombustivel>> buscarBombaCombustivel(){
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombaCombustivel());
    }

}
