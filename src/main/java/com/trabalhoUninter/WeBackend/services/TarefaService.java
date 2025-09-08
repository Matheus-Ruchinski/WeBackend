package com.trabalhoUninter.WeBackend.services;

import com.trabalhoUninter.WeBackend.dto.TarefaDto;
import com.trabalhoUninter.WeBackend.entities.Tarefa;
import com.trabalhoUninter.WeBackend.repositories.TarefaRepository;
import com.trabalhoUninter.WeBackend.services.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Transactional
    public TarefaDto insert(TarefaDto dto) {
        Tarefa entity = new Tarefa();
        entity.setResponsavel(dto.getResponsavel());
        entity.setTarefa(dto.getTarefa());
        entity.setEntrega(dto.getEntrega());

        entity = tarefaRepository.save(entity);

        return new TarefaDto(entity);
    }

    @Transactional(readOnly = true)
    public List<TarefaDto> findAll() {
        List<Tarefa> resultado = tarefaRepository.findAll();
        return resultado.stream().map(x -> new TarefaDto(x)).toList();
    }

    @Transactional(readOnly = true)
    public TarefaDto findById(Integer id) {
        Tarefa resultado = tarefaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não Encontrado"));
        TarefaDto dto = new TarefaDto(resultado);
        return dto;
    }

    @Transactional
    public TarefaDto update(Integer id, TarefaDto dto) {
        try {
            Tarefa entity = tarefaRepository.getReferenceById(id);

            if (dto.getResponsavel() != null) {
                entity.setResponsavel(dto.getResponsavel());
            }
            if (dto.getTarefa() != null) {
                entity.setTarefa(dto.getTarefa());
            }
            if (dto.getEntrega() != null) {
                entity.setEntrega(dto.getEntrega());
            }
            entity = tarefaRepository.save(entity);

            return new TarefaDto(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não Encontrado");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Integer id) {
        if (!tarefaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não Encontrado");
        }
        tarefaRepository.deleteById(id);
    }
}
