package com.agendacomunidade.service;

import com.agendacomunidade.model.Evento;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventoService {

    private List<Evento> eventos = new ArrayList<>();

    public List<Evento> listarEventos() {
        return eventos;
    }

    public Evento cadastrarEvento(Evento evento) {
        eventos.add(evento);
        return evento;
    }
}

