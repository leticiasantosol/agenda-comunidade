package com.agendacomunidade.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "eventos")
public class Evento {

    @NotBlank(message = "O título do evento deve ser informado.")
    private String titulo;

    @NotBlank(message = "A data do evento deve ser informada.")
    private String data;

    @NotBlank(message = "O horário do evento deve ser informado.")
    private String horario;

    @NotBlank(message = "O local do evento deve ser informado.")
    private String local;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
