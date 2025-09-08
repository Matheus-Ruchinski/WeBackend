package com.trabalhoUninter.WeBackend.repositories;

import com.trabalhoUninter.WeBackend.entities.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {
}
