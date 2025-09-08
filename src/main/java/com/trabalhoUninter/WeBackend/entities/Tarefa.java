package com.trabalhoUninter.WeBackend.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

@Entity
@Table(name = "tb_tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String responsavel;
    private String tarefa;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date entrega;

    public Tarefa() {

    }
    public Tarefa (int id, String responsavel, String tarefa, Date entrega) {
        this.id = id;
        this.responsavel = responsavel;
        this.tarefa = tarefa;
        this.entrega = entrega;
    }

    public int getId() {
        return id;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }

    public String getTarefa() {
        return tarefa;
    }

    public void setEntrega(Date entrega) {
        this.entrega = entrega;
    }

    public Date getEntrega() {
        return entrega;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarefa tarefa = (Tarefa) o;
        return id == tarefa.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
