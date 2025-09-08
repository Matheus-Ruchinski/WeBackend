package com.trabalhoUninter.WeBackend.controllers;

import com.trabalhoUninter.WeBackend.dto.TarefaDto;
import com.trabalhoUninter.WeBackend.services.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/tarefa")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaDto> insert(@RequestBody TarefaDto dto) {
        dto = tarefaService.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<TarefaDto>> findAll() {
        List<TarefaDto> resultado = tarefaService.findAll();
        return ResponseEntity.ok(resultado);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<TarefaDto> findById(@PathVariable Integer id) {
        TarefaDto resultado = tarefaService.findById(id);
        return ResponseEntity.ok(resultado);
    }

    @PutMapping(value = "/{id}")
    public TarefaDto update(@PathVariable Integer id, @RequestBody TarefaDto dto) {
        dto = tarefaService.update(id, dto);
        return dto;
    }

    @DeleteMapping(value = "/{id}")
    public void delete(@PathVariable Integer id) {
        tarefaService.delete(id);
    }
}
