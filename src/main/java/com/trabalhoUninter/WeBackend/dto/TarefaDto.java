package com.trabalhoUninter.WeBackend.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.trabalhoUninter.WeBackend.entities.Tarefa;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TarefaDto {

    private int id;
    private String responsavel;
    private String tarefa;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date entrega;

    public TarefaDto() {

    }

    public TarefaDto(Tarefa entity) {
        id = entity.getId();
        responsavel = entity.getResponsavel();
        tarefa = entity.getTarefa();
        entrega = entity.getEntrega();
    }

    public int getId() {
        return id;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public String getTarefa() {
        return tarefa;
    }

    public Date getEntrega() {
        return entrega;
    }
}
