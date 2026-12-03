package com.agendacomunidade.service;

import com.agendacomunidade.model.Evento;
import com.agendacomunidade.repository.EventoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<Evento> listarEventos() {
        return eventoRepository.findAll();
    }

    public Optional<Evento> buscarEventoPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento cadastrarEvento(Evento evento) {
        return eventoRepository.save(evento);
    }

    public boolean excluirEvento(Long id) {
        if (!eventoRepository.existsById(id)) {
            return false;
        }

        eventoRepository.deleteById(id);
        return true;
    }

    public Evento editarEvento(Long id, Evento novosDados) {
        Optional<Evento> resultado = eventoRepository.findById(id);

        if (resultado.isEmpty()) {
            return null;
        }

        Evento eventoExistente = resultado.get();

        eventoExistente.setTitulo(novosDados.getTitulo());
        eventoExistente.setData(novosDados.getData());
        eventoExistente.setHorario(novosDados.getHorario());
        eventoExistente.setLocal(novosDados.getLocal());

        return eventoRepository.save(eventoExistente);
    }
}

