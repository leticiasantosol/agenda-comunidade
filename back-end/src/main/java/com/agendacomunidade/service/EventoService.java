package com.agendacomunidade.service;

import com.agendacomunidade.model.Evento;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventoService {

    private Long proximoId = 1L;

    private List<Evento> eventos = new ArrayList<>();

    public List<Evento> listarEventos() {
        return eventos;
    }

    public Evento buscarEventoPorId(Long id) {
        for (Evento evento : eventos) {
            if (evento.getId().equals(id)) {
                return evento;
            }
        }

        return null;
    }

    public Evento cadastrarEvento(Evento evento) {
        evento.setId(proximoId);
        proximoId++;

        eventos.add(evento);

        return evento;
    }

    public boolean excluirEvento(Long id) {
        return eventos.removeIf(evento -> evento.getId().equals(id));
    }

    public Evento editarEvento(Long id, Evento novosDados) {
        Evento eventoExistente = buscarEventoPorId(id);

        if (eventoExistente == null) {
            return null;
        }

        eventoExistente.setTitulo(novosDados.getTitulo());
        eventoExistente.setData(novosDados.getData());
        eventoExistente.setHorario(novosDados.getHorario());
        eventoExistente.setLocal(novosDados.getLocal());

        return eventoExistente;
    }
}

