package com.agendacomunidade.model;
import jakarta.validation.constraints.NotBlank;

public class Evento {

    @NotBlank
    private String titulo;

    @NotBlank
    private String data;

    @NotBlank
    private String horario;

    @NotBlank
    private String local;

    private Long id;

    public Evento() {
    }

    public Evento(String titulo, String data, String horario, String local, Long id) {
        this.titulo = titulo;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
