package com.projeto.evento.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class EventosDTO {

    private Long id;

    @NotBlank(message = "O título do evento é obrigatório.")
    @Size(max = 100, message = "O título deve possuir no máximo 100 caracteres.")
    private String titulo;

    @Size(max = 1000, message = "A descrição deve possuir no máximo 1000 caracteres.")
    private String descricao;

    @NotNull(message = "A data e hora do evento são obrigatórias.")
    @FutureOrPresent(message = "A data e hora do evento não podem estar no passado.")
    private LocalDateTime dataHora;

    @Size(max = 200, message = "O local deve possuir no máximo 200 caracteres.")
    private String local;

    public EventosDTO() {
    }

    public EventosDTO(Long id, String titulo, String descricao,
                     LocalDateTime dataHora, String local) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataHora = dataHora;
        this.local = local;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }
}